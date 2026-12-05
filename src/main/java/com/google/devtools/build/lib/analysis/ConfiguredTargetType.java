// Copyright 2014 The Bazel Authors. All rights reserved.
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//    http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.devtools.build.lib.analysis;

import static com.google.common.base.Preconditions.checkNotNull;

import com.google.common.collect.ImmutableList;
import com.google.devtools.build.lib.starlarkbuildapi.core.TransitiveInfoCollectionApi;
import javax.annotation.Nullable;
import net.starlark.java.eval.CallUtils;
import net.starlark.java.syntax.StarlarkType;
import net.starlark.java.syntax.TypeContext;

/** A nominal Target that also satisfies structural annotations for its actual legacy fields. */
final class ConfiguredTargetType extends StarlarkType {
  private static final StarlarkType TARGET =
      checkNotNull(CallUtils.wrapStarlarkBuiltinAutoType(TransitiveInfoCollectionApi.class))
          .createStarlarkType();

  private final StarlarkType fields;

  ConfiguredTargetType(StarlarkType fields) {
    this.fields = fields;
  }

  @Override
  public ImmutableList<StarlarkType> getSupertypes(TypeContext context) {
    return ImmutableList.of(TARGET, fields);
  }

  @Override
  @Nullable
  public StarlarkType getField(String name, TypeContext context) {
    return fields.getField(name, context);
  }

  @Override
  public String typeRepr() {
    return TARGET.typeRepr();
  }

  @Override
  public boolean equals(Object other) {
    return other instanceof ConfiguredTargetType that && fields.equals(that.fields);
  }

  @Override
  public int hashCode() {
    return fields.hashCode();
  }
}
