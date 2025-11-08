package io.github.afamiliarquiet.be_a_doll.diary;

import io.github.afamiliarquiet.be_a_doll.letters.C2SCreativeEssenceAlterationLetter;
import io.github.afamiliarquiet.be_a_doll.letters.C2SEssenceAlterationLetter;
import io.github.afamiliarquiet.be_a_doll.letters.C2SKeysmashConfigSyncLetter;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class BeAPenPal {
	public static void fillPen() {
		ServerPlayNetworking.registerGlobalReceiver(C2SEssenceAlterationLetter.TYPE, C2SEssenceAlterationLetter::receive);
		ServerPlayNetworking.registerGlobalReceiver(C2SCreativeEssenceAlterationLetter.TYPE, C2SCreativeEssenceAlterationLetter::receive);
		ServerPlayNetworking.registerGlobalReceiver(C2SKeysmashConfigSyncLetter.TYPE, C2SKeysmashConfigSyncLetter::receive);
	}
}
