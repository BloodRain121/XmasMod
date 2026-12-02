package com.bloodrain.xmasmod.datagen;

import com.bloodrain.xmasmod.blocks.XMBlocks;
import com.bloodrain.xmasmod.item.XMItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class XMRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public XMRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, XMBlocks.SNOW_BRICKS.get(), 4)
                .pattern("aa")
                .pattern("aa")
                .define('a', Blocks.SNOW_BLOCK)
                .unlockedBy("has_snow_block", has(Blocks.SNOW_BLOCK))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, XMBlocks.SNOW_BRICK_SLAB.get(), 6)
                .pattern("aaa")
                .define('a', XMBlocks.SNOW_BRICKS)
                .unlockedBy("has_snow_bricks", has(XMBlocks.SNOW_BRICKS))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, XMBlocks.SNOW_BRICK_STAIRS.get(), 4)
                .pattern("a  ")
                .pattern("aa ")
                .pattern("aaa")
                .define('a', XMBlocks.SNOW_BRICKS)
                .unlockedBy("has_snow_bricks", has(XMBlocks.SNOW_BRICKS))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, XMItems.SUGAR_GLAZE)
                .requires(Items.BOWL)
                .requires(Items.SUGAR)
                .requires(Items.WATER_BUCKET)
                .unlockedBy("has_sugar", has(Items.SUGAR))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, XMItems.MULLET_WINE)
                .requires(Items.APPLE)
                .requires(Items.SWEET_BERRIES)
                .requires(Items.GLOW_BERRIES)
                .requires(Items.SUGAR)
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_apple", has(Items.APPLE))
                .unlockedBy("has_sugar", has(Items.SUGAR))
                .unlockedBy("has_sweet_berries", has(Items.SWEET_BERRIES))
                .unlockedBy("has_glow_berries", has(Items.GLOW_BERRIES))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, XMItems.SANTA_HAT)
                .pattern("ba ")
                .pattern("aaa")
                .pattern("bbb")
                .define('a', Blocks.RED_WOOL)
                .define('b', Blocks.WHITE_WOOL)
                .unlockedBy("has_red_wool", has(Blocks.RED_WOOL))
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, XMBlocks.CANDY_CANE_BLOCK.get(), 1)
                .pattern("aa")
                .pattern("aa")
                .define('a', XMItems.CANDY_CANE)
                .unlockedBy("has_candy_cane", has(XMItems.CANDY_CANE))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, XMItems.GINGERBREAD_MAN)
                .requires(XMItems.GINGERBREAD_DOUGH)
                .requires(XMItems.SUGAR_GLAZE)
                .requires(XMItems.BAKING_PAN_MAN)
                .unlockedBy("has_dough", has(XMItems.GINGERBREAD_DOUGH))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, XMItems.GINGERBREAD_STAR)
                .requires(XMItems.GINGERBREAD_DOUGH)
                .requires(XMItems.SUGAR_GLAZE)
                .requires(XMItems.BAKING_PAN_STAR)
                .unlockedBy("has_dough", has(XMItems.GINGERBREAD_DOUGH))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, XMItems.GINGERBREAD_TREE)
                .requires(XMItems.GINGERBREAD_DOUGH)
                .requires(XMItems.SUGAR_GLAZE)
                .requires(XMItems.BAKING_PAN_TREE)
                .unlockedBy("has_dough", has(XMItems.GINGERBREAD_DOUGH))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, XMItems.GINGERBREAD_DOUGH, 2)
                .requires(Items.WHEAT)
                .requires(Items.SUGAR)
                .requires(Items.EGG)
                .requires(Items.HONEYCOMB)
                .unlockedBy("has_honeycomb", has(Items.HONEYCOMB))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, XMItems.BIG_GINGERBREAD)
                .pattern("aaa")
                .pattern("bbb")
                .pattern("bbb")
                .define('a', XMItems.SUGAR_GLAZE)
                .define('b', XMItems.GINGERBREAD_DOUGH)
                .unlockedBy("has_sugar_glaze", has(XMItems.SUGAR_GLAZE))
                .unlockedBy("has_dough", has(XMItems.GINGERBREAD_DOUGH))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS, 4)
                .pattern("a")
                .pattern("b")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_RAINBOW, 4)
                .pattern(" a ")
                .pattern("cbd")
                .pattern(" ef")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.RED_DYE)
                .define('d', Items.BLUE_DYE)
                .define('e', Items.LIME_DYE)
                .define('f', Items.YELLOW_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_WHITE, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.WHITE_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_RED, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.RED_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_ORANGE, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.ORANGE_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_YELLOW, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.YELLOW_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_LIME, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.LIME_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_GREEN, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.GREEN_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_CYAN, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.CYAN_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_LIGHT_BLUE, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.LIGHT_BLUE_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_BLUE, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.BLUE_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_PURPLE, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.PURPLE_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_MAGENTA, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.MAGENTA_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, XMBlocks.STRING_LIGHTS_PINK, 4)
                .pattern("a")
                .pattern("b")
                .pattern("c")
                .define('a', Items.CHAIN)
                .define('b', Items.GLOWSTONE_DUST)
                .define('c', Items.PINK_DYE)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, XMItems.CANDY_CANE, 4)
                .pattern(" a ")
                .pattern("a a")
                .pattern("  a")
                .define('a', Items.SUGAR)
                .unlockedBy("has_sugar", has(Items.SUGAR))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, XMItems.CANDY_SWORD)
                .pattern("a")
                .pattern("a")
                .pattern("a")
                .define('a', XMItems.CANDY_CANE)
                .unlockedBy("has_sugar", has(Items.SUGAR))
                .save(recipeOutput);
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(XMItems.GINGERBREAD_DOUGH), RecipeCategory.FOOD, XMItems.BAKED_GINGERBREAD_DOUGH, 0.35F, 200)
                .unlockedBy("has_gingerbread_dough", has(XMItems.GINGERBREAD_DOUGH))
                .save(recipeOutput);
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(XMItems.GINGERBREAD_MAN), RecipeCategory.FOOD, XMItems.BAKED_GINGERBREAD_MAN, 0.35F, 200)
                .unlockedBy("has_gingerbread_dough", has(XMItems.GINGERBREAD_DOUGH))
                .save(recipeOutput);
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(XMItems.GINGERBREAD_STAR), RecipeCategory.FOOD, XMItems.BAKED_GINGERBREAD_STAR, 0.35F, 200)
                .unlockedBy("has_gingerbread_dough", has(XMItems.GINGERBREAD_DOUGH))
                .save(recipeOutput);
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(XMItems.GINGERBREAD_TREE), RecipeCategory.FOOD, XMItems.BAKED_GINGERBREAD_TREE, 0.35F, 200)
                .unlockedBy("has_gingerbread_dough", has(XMItems.GINGERBREAD_DOUGH))
                .save(recipeOutput);
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(XMItems.BIG_GINGERBREAD), RecipeCategory.FOOD, XMBlocks.BAKED_BIG_GINGERBREAD, 0.35F, 200)
                .unlockedBy("has_gingerbread_dough", has(XMItems.GINGERBREAD_DOUGH))
                .save(recipeOutput);
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(Items.IRON_INGOT), RecipeCategory.TOOLS, XMItems.BAKING_PAN_MAN)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(recipeOutput);
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(Items.IRON_INGOT), RecipeCategory.TOOLS, XMItems.BAKING_PAN_STAR)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(recipeOutput);
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(Items.IRON_INGOT), RecipeCategory.TOOLS, XMItems.BAKING_PAN_TREE)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(recipeOutput);
    }
}
