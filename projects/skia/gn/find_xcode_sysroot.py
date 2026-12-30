#!/usr/bin/env python
#
#
# Use of this source code is governed by a BSD-style license that can be
# found in the LICENSE file.

from __future__ import print_function

import subprocess
import sys

(sdk,) = sys.argv[1:]

print(subprocess.check_output([
    'xcrun', '--sdk', sdk, '--show-sdk-path']).decode('utf-8'))
