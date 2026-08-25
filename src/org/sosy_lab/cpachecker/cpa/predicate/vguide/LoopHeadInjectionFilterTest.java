// This file is part of CPAchecker,
// a tool for configurable software verification:
// https://cpachecker.sosy-lab.org
//
// SPDX-License-Identifier: Apache-2.0

package org.sosy_lab.cpachecker.cpa.predicate.vguide;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.Assert.assertThrows;
import static org.sosy_lab.cpachecker.cfa.model.CFANode.newDummyCFANode;

import java.util.Set;
import org.junit.Test;
import org.sosy_lab.cpachecker.cfa.model.CFANode;

public class LoopHeadInjectionFilterTest {

  @Test
  public void parseLoopHeadAllowlist_acceptsNodeLabelsAndNumbers() {
    assertThat(LoopHeadPrecisionInjector.parseLoopHeadAllowlist("N52, 57,N62"))
        .containsExactly(52, 57, 62);
  }

  @Test
  public void parseLoopHeadAllowlist_blankMeansAllHeads() {
    assertThat(LoopHeadPrecisionInjector.parseLoopHeadAllowlist(null)).isEmpty();
    assertThat(LoopHeadPrecisionInjector.parseLoopHeadAllowlist("  ")).isEmpty();
  }

  @Test
  public void parseLoopHeadAllowlist_rejectsMalformedInput() {
    assertThrows(
        IllegalArgumentException.class,
        () -> LoopHeadPrecisionInjector.parseLoopHeadAllowlist("N52,not-a-node"));
  }

  @Test
  public void allowsLoopHead_emptySetAllowsAllAndNonEmptySetFilters() {
    CFANode first = newDummyCFANode("first");
    CFANode second = newDummyCFANode("second");

    assertThat(LoopHeadPrecisionInjector.allowsLoopHead(Set.of(), first)).isTrue();
    assertThat(
            LoopHeadPrecisionInjector.allowsLoopHead(
                Set.of(first.getNodeNumber()), first))
        .isTrue();
    assertThat(
            LoopHeadPrecisionInjector.allowsLoopHead(
                Set.of(first.getNodeNumber()), second))
        .isFalse();
  }
}
