/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * https://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.conatia;

import static org.junit.jupiter.api.Assertions.assertEquals;

import jakarta.ai.agent.Action;
import jakarta.ai.agent.Agent;
import jakarta.ai.agent.Trigger;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;

import org.jboss.weld.environment.se.Weld;
import org.jboss.weld.environment.se.WeldContainer;
import org.junit.jupiter.api.Test;

class GenericOverrideTest {

    static final List<String> CALLS = new ArrayList<>();

    public abstract static class GenericBase<T> {
        @Action
        public void act(T value) {}
    }

    public record OverrideEvent(String id) {}

    @Agent
    @ApplicationScoped
    public static class OverridingAgent extends GenericBase<OverrideEvent> {
        @Trigger
        public void on(OverrideEvent event) {}

        @Override
        @Action
        public void act(OverrideEvent event) {
            CALLS.add("act");
        }
    }

    @Test
    void overriddenGenericActionRunsOnce() {
        CALLS.clear();

        try (WeldContainer container = new Weld("generic-override")
                .disableDiscovery()
                .addExtension(new org.eclipse.conatia.cdi.ConatiaExtension())
                .addBeanClasses(OverridingAgent.class)
                .initialize()) {
            container.getBeanManager().getEvent()
                    .select(OverrideEvent.class)
                    .fire(new OverrideEvent("1"));
            assertEquals(List.of("act"), CALLS);
        }
    }
}
