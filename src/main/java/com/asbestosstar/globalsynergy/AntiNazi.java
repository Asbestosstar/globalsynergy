package com.asbestosstar.globalsynergy;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.level.Level;

public class AntiNazi extends IronGolem{

	public AntiNazi(EntityType<? extends IronGolem> entityType, Level level) {
		super(entityType, level);
		// TODO Auto-generated constructor stub
		
		if(entityType.equals(GlobalSynergy.SALIOR_MOON.get())) {
			this.setHealth(200);
		}else {
			this.setHealth(50);
		}
		
		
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
