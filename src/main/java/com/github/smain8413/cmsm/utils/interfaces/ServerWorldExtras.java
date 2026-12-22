package com.github.smain8413.cmsm.utils.interfaces;

import com.github.smain8413.cmsm.utils.object_oriented.QueuedAction;
import com.github.smain8413.cmsm.utils.object_oriented.LavaLakeGenerator;


public interface ServerWorldExtras {
     void cmsm$runNextTick(QueuedAction action);
     Iterable<LavaLakeGenerator> cmsm$getLavaLakeGenerators();
     void cmsm$addLavaLakeGenerator(LavaLakeGenerator generator);
}
