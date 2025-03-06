package com.asbestosstar.globalsynergy;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SummonXP extends Goal {

	Mob mob;
	
	public SummonXP(Mob mob){
		this.mob=mob;
	}
	
	
	@Override
	public void tick() {
		int x = mob.getBlockX();
		int y = mob.getBlockY();
		int z = mob.getBlockZ();
		ExperienceOrb.award((ServerLevel)mob.level(), Vec3.atCenterOf(new BlockPos(x+1,y+1,z+1)), 1);
	}
	
	
	@Override
	public boolean canUse() {
		// TODO Auto-generated method stub
		return true;
	}

}
