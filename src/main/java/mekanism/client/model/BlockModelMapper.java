package mekanism.client.model;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public abstract class BlockModelMapper extends StateMapperBase {

    /** Freeze only resource names, never baked models or sprites, so the table survives resource reloads. */
    public final IStateMapper forBlock(Block block) {
        List<IBlockState> states = block.getBlockState().getValidStates();
        Map<IBlockState, ModelResourceLocation> variants = new IdentityHashMap<>(states.size());
        Map<ModelResourceLocation, ModelResourceLocation> distinct = new HashMap<>();
        for (IBlockState state : states) {
            ModelResourceLocation location = getModelResourceLocation(state);
            variants.put(state, distinct.computeIfAbsent(location, Function.identity()));
        }
        Map<IBlockState, ModelResourceLocation> snapshot = Collections.unmodifiableMap(variants);
        return ignored -> snapshot;
    }
}
