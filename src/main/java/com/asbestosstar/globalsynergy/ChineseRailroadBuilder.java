package com.asbestosstar.globalsynergy;

import javax.annotation.Nullable;

import com.google.common.base.Predicate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.goal.MoveBackToVillageGoal;
import net.minecraft.world.entity.ai.goal.OfferFlowerGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class ChineseRailroadBuilder extends IronGolem {

	public ChineseRailroadBuilder(EntityType<? extends IronGolem> entityType, Level level) {
		super(entityType, level);
		// TODO Auto-generated constructor stub

	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(1, new BuildRailRoad(this));
		this.goalSelector.addGoal(2, new OfferFlowerGoal(this));

	}

//	public void setHealth(float health) {
//		super.setHealth(health);
//	}

//	@Override
//    public static AttributeSupplier.Builder createAttributes() {
//        return Mob.createMobAttributes()
//            .add(Attributes.MAX_HEALTH, 100.0)
//            .add(Attributes.MOVEMENT_SPEED, 0.25)
//            .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
//            .add(Attributes.ATTACK_DAMAGE, 15.0)
//            .add(Attributes.STEP_HEIGHT, 1.0);
//    }

}

class BuildRailRoad extends MoveBackToVillageGoal {

	PathfinderMob mob;

	public BuildRailRoad(PathfinderMob mob) {
		super(mob, 0.15, false);
		this.mob = mob;
	}

//    @Override
//    public void start() {
//    	
//
//    	int x = mob.getBlockX();
//    	int y = mob.getBlockY();
//    	int z = mob.getBlockZ();
//    	
//    	// Loop until the current coordinates reach the wanted coordinates
//    	//while (x != wantedX || y != wantedY || z != wantedZ) {
//    		System.out.println("in loop");
//    	    if (x < wantedX) {
//    	        x++;
//    	    } else if (x > wantedX) {
//    	        x--; 
//    	    }
//    	    
//    	    if (y < wantedY) {
//    	        y++; 
//    	    } else if (y > wantedY) {
//    	        y--;
//    	    }
//    	    
//    	    if (z < wantedZ) {
//    	        z++; 
//    	    } else if (z > wantedZ) {
//    	        z--;
//    	    }
//
//    	    // Move the mob to the new coordinates
//    	    this.mob.getNavigation().moveTo(x, y, z, this.speedModifier);
//    	    
//    	    // Update the blocks in the world
//    	    mob.level().blockUpdated(new BlockPos(x, y - 1, z), Blocks.REDSTONE_BLOCK);
//    	    mob.level().blockUpdated(new BlockPos(x, y, z), Blocks.POWERED_RAIL);
//    	//}
//
//    	
//    	
//    }

	@Override
	public void tick() {
		int x = mob.getBlockX();
		int y = mob.getBlockY();
		int z = mob.getBlockZ();
		handleTurn(x, y, z);
		BlockPos entitypos = new BlockPos(x, y, z);
		if (!mob.level().getBlockState(entitypos).equals(Blocks.POWERED_RAIL.defaultBlockState())) {
			mob.level().setBlock(new BlockPos(x, y - 1, z), Blocks.REDSTONE_BLOCK.defaultBlockState(), 2);
			mob.level().setBlock(entitypos, Blocks.POWERED_RAIL.defaultBlockState(), 2);
		}
	}

	public void handleTurn(int x, int y, int z) {
		// Prepare block positions that we test
		BlockPos posZPlus = new BlockPos(x, y, z + 1);
		BlockPos posXPlus = new BlockPos(x + 1, y, z + 1);
		BlockPos posZMinus = new BlockPos(x, y, z - 1);
		BlockPos posXMinus = new BlockPos(x - 1, y, z - 1);

		// For additional checks along the X axis:
		BlockPos posXPlus2 = new BlockPos(x + 1, y, z);
		BlockPos posZPlus2 = new BlockPos(x + 1, y, z + 1);
		BlockPos posXMinus2 = new BlockPos(x - 1, y, z);
		BlockPos posZMinus2 = new BlockPos(x - 1, y, z - 1);

		// Get the mob's forward vector (normalized)
		// Depending on your API you might use getViewVector(1.0F) or similar.
		Vec3 forward = mob.getViewVector(1.0F);
		// Get mob's position as a vector. Adjust if you need the eyes position.
		Vec3 mobPos = mob.position();

		// Helper method to check if the block is in front (or to the side) of the mob.
		// It computes the dot product between forward and the vector from mob to block
		// center.
		// Returns true if the result is positive.
		Predicate<BlockPos> isInFront = (pos) -> {
			// It is usually best to use the center of the block; add 0.5 to x, y, z
			Vec3 blockCenter = new Vec3(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
			Vec3 toBlock = blockCenter.subtract(mobPos);
			return toBlock.dot(forward) > 0;
		};

		// Instead of iterating over every block state and checking for string matching,
		// you may want to
		// pre-calculate the default state for powered rail.
		BlockState poweredRailState = Blocks.POWERED_RAIL.defaultBlockState();
		BlockState railState = Blocks.RAIL.defaultBlockState();

		// For each rail state that is a powered rail...
		// (If you need to consider variants you can check with the block type)
		Block.BLOCK_STATE_REGISTRY.forEach((state) -> {
			if (state.toString().contains("minecraft:powered_rail")) {

				// Check if there is a powered rail at posZPlus and not at posXPlus, and ensure
				// it's in front.
				if (mob.level().getBlockState(posZPlus).equals(state)
						&& !mob.level().getBlockState(posXPlus).equals(state) && isInFront.test(posZPlus)) {
					mob.level().setBlock(posZPlus, railState, 2);
				}

				// Check if there is a powered rail at posZMinus and not at posXMinus, and
				// ensure it's in front.
				if (mob.level().getBlockState(posZMinus).equals(state)
						&& !mob.level().getBlockState(posXMinus).equals(state) && isInFront.test(posZMinus)) {
					mob.level().setBlock(posZMinus, railState, 2);
				}

				// Check powered rail in the positive X direction:
				if (mob.level().getBlockState(posXPlus2).equals(state)
						&& !mob.level().getBlockState(posZPlus2).equals(state) && isInFront.test(posXPlus2)) {
					mob.level().setBlock(posXPlus2, railState, 2);
				}

				// Check powered rail at posXMinus2, but here the check is done using the
				// default powered rail state.
				if (mob.level().getBlockState(posXMinus2).equals(poweredRailState)
						&& !mob.level().getBlockState(posZMinus2).equals(poweredRailState)
						&& isInFront.test(posXMinus2)) {
					mob.level().setBlock(posXMinus2, railState, 2);
				}
			}
		});
	}

	@Nullable
	@Override
	protected Vec3 getPosition() {
		ServerLevel serverLevel = (ServerLevel) this.mob.level();
		BlockPos mobBlockPos = this.mob.blockPosition();
		SectionPos currentSection = SectionPos.of(mobBlockPos);
		SectionPos targetSection = BehaviorUtils.findSectionClosestToVillage(serverLevel, currentSection, 50);

		// If the target section is different, compute the position in a straight line
		// toward the section center
		if (!targetSection.equals(currentSection)) {
			// Get the center of the target section and convert to a Vec3 at the bottom
			// center
			Vec3 targetCenter = Vec3.atBottomCenterOf(targetSection.center());
			Vec3 mobPos = this.mob.position();
			// Compute the direction vector from mob to the target center
			Vec3 direction = targetCenter.subtract(mobPos);
			// Avoid potential division by zero in case mob is already at the center
			if (direction.lengthSqr() == 0) {
				return null;
			}
			direction = direction.normalize();

			// Choose a distance to move along the direction.
			// Here we use 100 units. You can bound the distance based on your game logic.
			double distance = 100;
			Vec3 newPos = mobPos.add(direction.scale(distance));
			return newPos;
		} else {
			// System.out.println("nil");
			return null;
		}
	}

	@Override
	public void stop() {
		this.mob.getNavigation().stop();
		super.stop();
	}

	@Override
	public boolean canUse() {
		// TODO Auto-generated method stub
		Vec3 pos = this.getPosition();
		if (pos != null) {
			// System.out.println("not nil");
			this.wantedX = pos.x;
			this.wantedY = pos.y;
			this.wantedZ = pos.z;
		}
		return true;
	}

}