package io.github.afamiliarquiet.be_a_doll.letters;

import io.github.afamiliarquiet.be_a_doll.BeADoll;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

public record S2CDollRepairedLetter(int entityId, ItemStack material) implements FabricPacket {
	public static final Identifier ID = BeADoll.id("doll_repaired_letter");
	public static final PacketType<S2CDollRepairedLetter> TYPE = PacketType.create(ID, S2CDollRepairedLetter::create);

	private static S2CDollRepairedLetter create(PacketByteBuf packetByteBuf) {
		return new S2CDollRepairedLetter(packetByteBuf.readVarInt(), packetByteBuf.readItemStack());
	}

	@Override
	public void write(PacketByteBuf packetByteBuf) {
		packetByteBuf.writeVarInt(entityId);
		packetByteBuf.writeItemStack(material);
	}

	@Override
	public PacketType<?> getType() {
		return TYPE;
	}
}
