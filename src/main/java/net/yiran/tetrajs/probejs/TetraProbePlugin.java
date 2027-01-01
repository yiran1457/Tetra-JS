package net.yiran.tetrajs.probejs;

import moe.wolfgirl.probejs.plugin.ProbeJSPlugin;
import moe.wolfgirl.probejs.snippet.SnippetRegisterer;
import moe.wolfgirl.probejs.typescript.ClassPath;
import moe.wolfgirl.probejs.typescript.base.AliasRegistrar;
import moe.wolfgirl.probejs.typescript.base.DocumentRegistrar;
import moe.wolfgirl.probejs.typescript.document.Members;
import moe.wolfgirl.probejs.typescript.document.TypeDecl;
import moe.wolfgirl.probejs.typescript.document.Types;
import moe.wolfgirl.probejs.typescript.document.base.KindAware;
import moe.wolfgirl.probejs.typescript.document.base.Type;
import net.yiran.tetrajs.util.StaticMapGetterHelper;
import se.mickelus.tetra.aspect.ItemAspect;
import se.mickelus.tetra.effect.ItemEffect;

public class TetraProbePlugin extends ProbeJSPlugin {
    private static final ClassPath SPECIAL = ClassPath.special("types.Special");

    @Override
    public void addSpecialDocuments(DocumentRegistrar documents) {
        var special = Members.clazz(SPECIAL).kind(KindAware.Kind.NAMESPACE);
        var effects = StaticMapGetterHelper.getEffects().values().stream()
                .map(ItemEffect::getKey).sorted().map(Types::literal).toArray(Type[]::new);
        var aspects = StaticMapGetterHelper.getAspects().values().stream()
                .map(ItemAspect::getKey).sorted().map(Types::literal).toArray(Type[]::new);
        special.member(new TypeDecl(Types.namespaced(SPECIAL, "ItemEffect").asClassPath(), Types.union(effects), false));
        special.member(new TypeDecl(Types.namespaced(SPECIAL, "ItemAspect").asClassPath(), Types.union(aspects), false));
        documents.addDocument(SPECIAL, special.build());
    }

    @Override
    public void addTypeAlias(AliasRegistrar registrar) {
        registrar.addInputAlias(ItemEffect.class, Types.namespaced(SPECIAL, "ItemEffect"));
        registrar.addInputAlias(ItemAspect.class, Types.namespaced(SPECIAL, "ItemAspect"));
    }

    @Override
    public void addSnippets(SnippetRegisterer dump) {
        dump.snippet("ItemEffect")
                .prefix("@ItemEffect")
                .choices(
                        StaticMapGetterHelper.getEffects()
                                .values()
                                .stream()
                                .map(ItemEffect::getKey)
                                .sorted()
                                .toList()
                );
        dump.snippet("ItemAspect")
                .prefix("@ItemAspect")
                .choices(
                        StaticMapGetterHelper.getAspects()
                                .values()
                                .stream()
                                .map(ItemAspect::getKey)
                                .sorted()
                                .toList()
                );
    }
}
