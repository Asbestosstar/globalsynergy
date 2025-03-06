package com.asbestosstar.globalsynergy;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class Chef extends Villager {

	public Chef(EntityType<? extends Villager> entityType, Level level) {
		super(entityType, level);
		// TODO Auto-generated constructor stub

	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.goalSelector.addGoal(1, new SummonFood(this));
		//this.goalSelector.addGoal(2, new OfferFlowerGoal(this));

	}


	
	
	
	
	

}


class SummonFood extends Goal {

	Mob mob;
	
	public SummonFood(Mob mob){
		this.mob=mob;
	}
	
	
	@Override
	public void tick() {
		Item[] foods = {Items.COOKED_BEEF,Items.COOKED_CHICKEN,Items.COOKED_COD,Items.COOKED_MUTTON,Items.COOKED_PORKCHOP,Items.COOKED_RABBIT,Items.COOKED_SALMON,Items.CAKE};
		int randomNum = (int)(Math.random() * (foods.length-1 - 0 + 1)) + 0;
		Item food = foods[randomNum];	
		food.createEntity(mob.level(), mob, new ItemStack(food));
		//ExperienceOrb.award((ServerLevel)mob.level(), Vec3.atCenterOf(new BlockPos(x+1,y+1,z+1)), 1);
	}
	
	
	@Override
	public boolean canUse() {
		// TODO Auto-generated method stub
		return true;
	}

}

