package org.batfish.dataplane.ibdp;

import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;
import org.batfish.common.BatfishException;
import org.batfish.common.util.BatfishObjectMapper;

/** Parser for JSONL-based external OSPF inter-area route injection file. */
final class ExternalOspfInterAreaRouteParser {

  private ExternalOspfInterAreaRouteParser() {}

  static List<ExternalOspfInterAreaRoute> parseJsonLines(String fileContents) {
    ImmutableList.Builder<ExternalOspfInterAreaRoute> builder = ImmutableList.builder();
    String[] lines = fileContents.split("\\R");
    for (int i = 0; i < lines.length; i++) {
      String line = lines[i].trim();
      if (line.isEmpty() || line.startsWith("#")) {
        continue;
      }
      try {
        builder.add(BatfishObjectMapper.mapper().readValue(line, ExternalOspfInterAreaRoute.class));
      } catch (IOException e) {
        throw new BatfishException(
            String.format("Error parsing external OSPF IA injections at line %d", i + 1), e);
      }
    }
    return builder.build();
  }
}