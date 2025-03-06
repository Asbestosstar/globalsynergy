package com.asbestosstar.globalsynergy;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(GlobalSynergy.MODID)
public class GlobalSynergy
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "globalsynergy";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, MODID);
    
    
    public static final DeferredHolder<EntityType<?>, EntityType<AntiNazi>> SALIOR_MOON = register(
            "salior_moon", EntityType.Builder.of(AntiNazi::new, MobCategory.MISC).sized(1.4F, 2.7F).clientTrackingRange(15)
        );
    
    public static final DeferredHolder<EntityType<?>, EntityType<AntiNazi>> RUSSIAN_SOLDIER = register(
            "russian_soldier", EntityType.Builder.of(AntiNazi::new, MobCategory.MISC).sized(1F, 2F).clientTrackingRange(10)
        );
    
    public static final DeferredHolder<EntityType<?>, EntityType<ChineseRailroadBuilder>> CHINESE_RAILROAD_BUILDER = register(
            "chinese_railroad_builder", EntityType.Builder.of(ChineseRailroadBuilder::new, MobCategory.MISC).sized(1F, 2F).clientTrackingRange(10)
        );
    
    public static final DeferredHolder<EntityType<?>, EntityType<KoreanLibrarian>> KOREAN_LIBRARIAN = register(
            "korean_librarian", EntityType.Builder.of(KoreanLibrarian::new, MobCategory.MISC).sized(1F, 2F).clientTrackingRange(10)
        );
    
    
    public static final DeferredHolder<EntityType<?>, EntityType<AntiNazi>> IRANIAN_SOLDIER = register(
            "iranian_solider", EntityType.Builder.of(AntiNazi::new, MobCategory.MISC).sized(1F, 2F).clientTrackingRange(10)
        );
    
    public static final DeferredHolder<EntityType<?>, EntityType<Chef>> MEXICAN_CHEF = register(
            "mexican_chef", EntityType.Builder.of(Chef::new, MobCategory.MISC).sized(1F, 2F).clientTrackingRange(10)
        );
    
    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String key, EntityType.Builder<T> builder) {
        //return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    	return ENTITIES.register(key, () -> builder.build(key));
    }
    



    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public GlobalSynergy(IEventBus modEventBus, ModContainer modContainer)
    {    	
    	
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        
        ENTITIES.register(modEventBus);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
 

        modEventBus.addListener(this::onAttributeCreation);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.logDirtBlock)
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));

        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS)
        {
        	
        }

    
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
    
    public void onAttributeCreation(EntityAttributeCreationEvent attr) {
    	attr.put(this.SALIOR_MOON.get(), Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100.0)
                .add(Attributes.MOVEMENT_SPEED, 3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.3)
                .add(Attributes.ATTACK_DAMAGE, 15.0)
                .add(Attributes.STEP_HEIGHT, 1.0).build());
    	
    	
    	attr.put(this.RUSSIAN_SOLDIER.get(), Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 50.0)
                .add(Attributes.MOVEMENT_SPEED, 1.5)
                .add(Attributes.KNOCKBACK_RESISTANCE, 2)
                .add(Attributes.ATTACK_DAMAGE, 10.0)
                .add(Attributes.STEP_HEIGHT, 1.0).build());
    	
    	attr.put(this.CHINESE_RAILROAD_BUILDER.get(), Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.ATTACK_DAMAGE, 2.0)
                .add(Attributes.STEP_HEIGHT, 1).build());
    	
    	attr.put(this.KOREAN_LIBRARIAN.get(), Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 1.1)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.ATTACK_DAMAGE, 2.0)
                .add(Attributes.STEP_HEIGHT, 1).build());
    	
    	attr.put(this.IRANIAN_SOLDIER.get(), Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 50.0)
                .add(Attributes.MOVEMENT_SPEED, 1.5)
                .add(Attributes.KNOCKBACK_RESISTANCE, 2)
                .add(Attributes.ATTACK_DAMAGE, 10.0)
                .add(Attributes.STEP_HEIGHT, 1.0).build());
    	
    	attr.put(this.MEXICAN_CHEF.get(), Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 1.1)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.ATTACK_DAMAGE, 2.0)
                .add(Attributes.STEP_HEIGHT, 1).build());
    	
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
  
        	EntityRenderers.register(GlobalSynergy.RUSSIAN_SOLDIER.get(), RussianSoldierRenderer::new);
        	EntityRenderers.register(GlobalSynergy.SALIOR_MOON.get(), SaliorMoonRenderer::new);
        	EntityRenderers.register(GlobalSynergy.CHINESE_RAILROAD_BUILDER.get(), ChineseRailroadBuilderRenderer::new);
        	EntityRenderers.register(GlobalSynergy.KOREAN_LIBRARIAN.get(), KoreanLibrarianRenderer::new);
        	EntityRenderers.register(GlobalSynergy.IRANIAN_SOLDIER.get(), IranianSoldierRenderer::new);
        	EntityRenderers.register(GlobalSynergy.MEXICAN_CHEF.get(), MexicanChefRenderer::new);

        
        }
    }
}
