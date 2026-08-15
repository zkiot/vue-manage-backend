package com.zk.myapp.shared.api;

import java.util.List;

public record PageResult<T>(
        List<T> list,
        long pageTotal,
        int page,
        int size
) {
}
