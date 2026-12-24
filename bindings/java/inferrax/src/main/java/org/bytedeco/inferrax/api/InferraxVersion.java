package org.bytedeco.inferrax.api;
/** Version alignment with upstream erfanzar/inferrax 0.1.0 (Cargo.toml version = "0.1.0", edition 2024, rust-version 1.87). */
public final class InferraxVersion {
  private InferraxVersion() {}
  public static final String UpstreamVersion = "0.1.0";
  public static final String UpstreamRepo = "https://github.com/erfanzar/inferrax";
  public static final String ArtifactVersion = "0.1.0-1.5.14";
  public static String Version() { return UpstreamVersion; }
}
