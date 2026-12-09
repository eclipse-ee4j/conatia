/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * https://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */
package org.eclipse.conatia.spi;

/**
 * Creates a {@link ChatModel} from configuration. Factories are discovered with
 * {@link java.util.ServiceLoader} through the application's class loader and selected by the
 * value of {@code conatia.llm.provider}, so an application can bring its own provider without
 * Conatia knowing about it.
 */
public interface ChatModelFactory {

    /**
     * @return the name {@code conatia.llm.provider} selects this factory by
     */
    String name();

    /**
     * @param settings the application's {@code conatia.llm.*} configuration
     * @return a thread-safe model
     */
    ChatModel create(ModelSettings settings);
}
