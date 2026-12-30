# Use of this source code is governed by a BSD-style license that can be
# found in the LICENSE file.


from . import api as _api

DEPS = [
  'env',
  'recipe_engine/path',
]


API = _api.GitApi
