package org.batfish.dataplane.ibdp;

import static com.google.common.base.Preconditions.checkArgument;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.batfish.datamodel.Ip;
import org.batfish.datamodel.OspfInterAreaRoute;
import org.batfish.datamodel.Prefix;

/** External OSPF inter-area route injection entry loaded at dataplane initialization. */
@ParametersAreNonnullByDefault
final class ExternalOspfInterAreaRoute implements Serializable {

  private static final String PROP_PREFIX = "prefix";
  private static final String PROP_TARGET_NODE = "targetNode";
  private static final String PROP_TARGET_VRF = "targetVrf";
  private static final String PROP_AREA = "area";
  private static final String PROP_METRIC = "metric";
  private static final String PROP_NEXT_HOP_IP = "nextHopIp";
  private static final String PROP_TAG = "tag";

  private final @Nonnull Prefix _prefix;
  private final @Nonnull String _targetNode;
  private final @Nonnull String _targetVrf;
  private final long _area;
  private final long _metric;
  private final @Nonnull Ip _nextHopIp;
  private final long _tag;

  @JsonCreator
  private static @Nonnull ExternalOspfInterAreaRoute create(
      @JsonProperty(PROP_PREFIX) @Nullable Prefix prefix,
      @JsonProperty(PROP_TARGET_NODE) @Nullable String targetNode,
      @JsonProperty(PROP_TARGET_VRF) @Nullable String targetVrf,
      @JsonProperty(PROP_AREA) @Nullable Long area,
      @JsonProperty(PROP_METRIC) @Nullable Long metric,
      @JsonProperty(PROP_NEXT_HOP_IP) @Nullable Ip nextHopIp,
      @JsonProperty(PROP_TAG) @Nullable Long tag) {
    checkArgument(prefix != null, "Missing %s", PROP_PREFIX);
    checkArgument(targetNode != null, "Missing %s", PROP_TARGET_NODE);
    checkArgument(targetVrf != null, "Missing %s", PROP_TARGET_VRF);
    checkArgument(area != null, "Missing %s", PROP_AREA);
    checkArgument(metric != null, "Missing %s", PROP_METRIC);
    checkArgument(nextHopIp != null, "Missing %s", PROP_NEXT_HOP_IP);
    return new ExternalOspfInterAreaRoute(
        prefix, targetNode, targetVrf, area, metric, nextHopIp, tag == null ? 0L : tag);
  }

  private ExternalOspfInterAreaRoute(
      Prefix prefix,
      String targetNode,
      String targetVrf,
      long area,
      long metric,
      Ip nextHopIp,
      long tag) {
    _prefix = prefix;
    _targetNode = targetNode;
    _targetVrf = targetVrf;
    _area = area;
    _metric = metric;
    _nextHopIp = nextHopIp;
    _tag = tag;
  }

  @JsonProperty(PROP_PREFIX)
  public @Nonnull Prefix getPrefix() {
    return _prefix;
  }

  @JsonProperty(PROP_TARGET_NODE)
  public @Nonnull String getTargetNode() {
    return _targetNode;
  }

  @JsonProperty(PROP_TARGET_VRF)
  public @Nonnull String getTargetVrf() {
    return _targetVrf;
  }

  @JsonProperty(PROP_AREA)
  public long getArea() {
    return _area;
  }

  @JsonProperty(PROP_METRIC)
  public long getMetric() {
    return _metric;
  }

  @JsonProperty(PROP_NEXT_HOP_IP)
  public @Nonnull Ip getNextHopIp() {
    return _nextHopIp;
  }

  @JsonProperty(PROP_TAG)
  public long getTag() {
    return _tag;
  }

  public @Nonnull OspfInterAreaRoute toRoute(int admin, String nextHopInterface) {
    return OspfInterAreaRoute.builder()
        .setNetwork(_prefix)
        .setAdmin(admin)
        .setMetric(_metric)
        .setArea(_area)
        .setNextHopInterface(nextHopInterface)
        .setNextHopIp(_nextHopIp)
        .setTag(_tag)
        .build();
  }
}