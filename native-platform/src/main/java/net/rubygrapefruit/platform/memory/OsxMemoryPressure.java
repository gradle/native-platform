/*
 * Copyright 2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package net.rubygrapefruit.platform.memory;

/**
 * The system-wide memory pressure level reported by the macOS kernel
 * ({@literal kern.memorystatus_vm_pressure_level}).
 *
 * <p>
 * This is the same signal that drives {@literal DISPATCH_SOURCE_TYPE_MEMORYPRESSURE} notifications
 * and the memory pressure graph in Activity Monitor. Unlike page counts, it accounts for the state
 * of the memory compressor and swap.
 * </p>
 */
public enum OsxMemoryPressure {
    NORMAL,
    WARNING,
    CRITICAL,
    /**
     * The kernel did not report a known pressure level.
     */
    UNKNOWN;

    /**
     * Maps a raw {@literal kern.memorystatus_vm_pressure_level} value.
     * The kernel uses the {@literal DISPATCH_MEMORYPRESSURE_*} values: 1 for normal, 2 for warning and 4 for critical.
     */
    public static OsxMemoryPressure fromKernelLevel(int level) {
        switch (level) {
            case 1:
                return NORMAL;
            case 2:
                return WARNING;
            case 4:
                return CRITICAL;
            default:
                return UNKNOWN;
        }
    }
}
