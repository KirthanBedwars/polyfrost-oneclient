

package net.minecraftforge.fml.common.functions;

import net.minecraftforge.fml.common.ModContainer;

import com.google.common.base.Function;

public class ModNameFunction implements Function<ModContainer, String>
{
    @Override
    public String apply(ModContainer input)
    {
        return input.getName();
    }

}