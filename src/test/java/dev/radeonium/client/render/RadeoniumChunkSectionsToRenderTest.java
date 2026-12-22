package dev.radeonium.client.render;

import net.minecraft.client.renderer.chunk.SectionMesh;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RadeoniumChunkSectionsToRenderTest {
    @Test
    void modelOwnedDrawUsesRadeoniumIndexCountWithoutVanillaDrawMetadata() {
        MinecraftSectionGpuCache.LayerBuffers owned =
                new MinecraftSectionGpuCache.LayerBuffers(null, 12, 18, "BLOCK", "QUADS");

        SectionMesh.SectionDraw draw = RadeoniumChunkSectionsToRender.modelOwnedDraw(owned);

        assertNotNull(draw);
        assertEquals(18, draw.indexCount());
        assertNull(draw.indexType());
        assertFalse(draw.hasCustomIndexBuffer());
    }

    @Test
    void modelOwnedDrawRejectsMissingOrEmptyUploads() {
        assertNull(RadeoniumChunkSectionsToRender.modelOwnedDraw(null));
        assertNull(RadeoniumChunkSectionsToRender.modelOwnedDraw(
                new MinecraftSectionGpuCache.LayerBuffers(null, 0, 0, "BLOCK", "QUADS")));
    }
}
