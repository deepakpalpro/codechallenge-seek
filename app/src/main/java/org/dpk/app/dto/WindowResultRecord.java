package org.dpk.app.dto;

import java.util.List;

public  record  WindowResultRecord (int total, List<TrafficRecord> window){}