#!/bin/sh

export  SHLIB_PATH=/usr/lib:/opt/oracle/product/11.2.0/lib32
export  PATH=/opt/oracle/product/11.2.0/bin:/usr/bin:/usr/ccs/bin:/usr/contrib/bin:/usr/contrib/Q4/bin:/opt/perl/bin:/opt/gvsd/bin:/opt/ipf/bin:/opt/nettladm/bin:/opt/fcms/bin:/opt/wbem/bin:/opt/wbem/sbin:/opt/sas/bin:/opt/graphics/common/bin:/opt/hpvm/bin:/opt/atok/bin:/usr/bin/X11:/usr/contrib/bin/X11:/opt/sec_mgmt/bastille/bin:/opt/caliper/bin:/opt/drd/bin:/opt/dsau/bin:/opt/dsau/sbin:/opt/resmon/bin:/opt/firefox:/opt/perf/bin:/opt/ignite/bin:/usr/contrib/kwdb/bin:/opt/perl_32/bin:/opt/perl_64/bin:/opt/prm/bin:/opt/propplus/bin:/opt/sfm/bin:/etc/cmcluster/scripts/tkit/vtn:/opt/swm/bin:/opt/sec_mgmt/spc/bin:/opt/ssh/bin:/opt/swa/bin:/opt/hpsmh/bin:/opt/thunderbird:/opt/sentinel/bin:/opt/langtools/bin:/opt/gwlm/bin:.
export  NLS_LANG=Japanese_Japan.JA16SJISTILDE
export  COLUMNS=150
export  ORACLE_BASE=/opt/oracle
export  ERASE=^H
export  ORA_NLS10=/opt/oracle/product/11.2.0/nls/data
export  SHELL=/usr/bin/sh
export  HOME=/home/oracle
export  LD_LIBRARY_PATH=/usr/lib:/opt/oracle/product/11.2.0/lib
export  ORACLE_HOME=/opt/oracle/product/11.2.0
export  TZ=JST-9

if [ $Host   = "ksedbs21" ]; then

sqlplus streamadmin/streamadmin <<SQL0
spool delsubrep.log

set echo on

begin
DBMS_CAPTURE_ADM.STOP_CAPTURE(capture_name => 'SUB_STREAM_CAPTURE'); 
DBMS_PROPAGATION_ADM.Stop_PROPAGATION( propagation_name => 'SUB_STREAM_PROPAGATE');
end;
/
begin
DBMS_PROPAGATION_ADM.DROP_PROPAGATION(
  propagation_name      => 'SUB_STREAM_PROPAGATE',
  drop_unused_rule_sets => TRUE);
END;
/
begin
DBMS_CAPTURE_ADM.DROP_CAPTURE(
   capture_name          => 'SUB_STREAM_CAPTURE',
   drop_unused_rule_sets => TRUE);

END;
/
begin
DBMS_STREAMS_ADM.REMOVE_QUEUE(
    queue_name              => 'STREAMADMIN.SUB_STREAMS_QUEUE',
    cascade                 => FALSE,
    drop_unused_queue_table => TRUE);
END;
/

conn streamadmin/streamadmin@alw
begin
DBMS_APPLY_ADM.STOP_APPLY(apply_name => 'SUB_STREAM_APPLY'); 
end;
/

exec DBMS_APPLY_ADM.DELETE_ALL_ERRORS(apply_name=>'SUB_STREAM_APPLY');
/

begin
DBMS_APPLY_ADM.DROP_APPLY(
apply_name => 'SUB_STREAM_APPLY',
drop_unused_rule_sets  =>  TRUE ); 
end;
/

begin
DBMS_STREAMS_ADM.REMOVE_QUEUE(
    queue_name              => 'STREAMADMIN.SUB_STREAMS_QUEUE',
    cascade                 => FALSE,
    drop_unused_queue_table => TRUE);
END;
/

spool off
SQL0
fi

if [ $Host   = "ksedbs22" ]; then

sqlplus streamadmin/streamadmin <<SQL0
spool delsubrep.log

set echo on

begin
DBMS_CAPTURE_ADM.STOP_CAPTURE(capture_name => 'SUB_STREAM_CAPTURE'); 
DBMS_PROPAGATION_ADM.Stop_PROPAGATION( propagation_name => 'SUB_STREAM_PROPAGATE');
end;
/
begin
DBMS_PROPAGATION_ADM.DROP_PROPAGATION(
  propagation_name      => 'SUB_STREAM_PROPAGATE',
  drop_unused_rule_sets => TRUE);
END;
/
begin
DBMS_CAPTURE_ADM.DROP_CAPTURE(
   capture_name          => 'SUB_STREAM_CAPTURE',
   drop_unused_rule_sets => TRUE);

END;
/
begin
DBMS_STREAMS_ADM.REMOVE_QUEUE(
    queue_name              => 'STREAMADMIN.SUB_STREAMS_QUEUE',
    cascade                 => FALSE,
    drop_unused_queue_table => TRUE);
END;
/

conn streamadmin/streamadmin@alw
begin
DBMS_APPLY_ADM.STOP_APPLY(apply_name => 'SUB_STREAM_APPLY'); 
end;
/

exec DBMS_APPLY_ADM.DELETE_ALL_ERRORS(apply_name=>'SUB_STREAM_APPLY');
/

begin
DBMS_APPLY_ADM.DROP_APPLY(
apply_name => 'SUB_STREAM_APPLY',
drop_unused_rule_sets  =>  TRUE ); 
end;
/

begin
DBMS_STREAMS_ADM.REMOVE_QUEUE(
    queue_name              => 'STREAMADMIN.SUB_STREAMS_QUEUE',
    cascade                 => FALSE,
    drop_unused_queue_table => TRUE);
END;
/

spool off
SQL0
fi

if [ $Host   = "kswdbs21" ]; then

sqlplus streamadmin/streamadmin <<SQL0
spool delsubrep.log

set echo on

begin
DBMS_CAPTURE_ADM.STOP_CAPTURE(capture_name => 'SUB_STREAM_CAPTURE'); 
DBMS_PROPAGATION_ADM.Stop_PROPAGATION( propagation_name => 'SUB_STREAM_PROPAGATE');
end;
/
begin
DBMS_PROPAGATION_ADM.DROP_PROPAGATION(
  propagation_name      => 'SUB_STREAM_PROPAGATE',
  drop_unused_rule_sets => TRUE);
END;
/
begin
DBMS_CAPTURE_ADM.DROP_CAPTURE(
   capture_name          => 'SUB_STREAM_CAPTURE',
   drop_unused_rule_sets => TRUE);

END;
/
begin
DBMS_STREAMS_ADM.REMOVE_QUEUE(
    queue_name              => 'STREAMADMIN.SUB_STREAMS_QUEUE',
    cascade                 => FALSE,
    drop_unused_queue_table => TRUE);
END;
/

conn streamadmin/streamadmin@ale
begin
DBMS_APPLY_ADM.STOP_APPLY(apply_name => 'SUB_STREAM_APPLY'); 
end;
/

exec DBMS_APPLY_ADM.DELETE_ALL_ERRORS(apply_name=>'SUB_STREAM_APPLY');
/

begin
DBMS_APPLY_ADM.DROP_APPLY(
apply_name => 'SUB_STREAM_APPLY',
drop_unused_rule_sets  =>  TRUE ); 
end;
/

begin
DBMS_STREAMS_ADM.REMOVE_QUEUE(
    queue_name              => 'STREAMADMIN.SUB_STREAMS_QUEUE',
    cascade                 => FALSE,
    drop_unused_queue_table => TRUE);
END;
/

spool off
SQL0
fi

if [ $Host   = "kswdbs22" ]; then

sqlplus streamadmin/streamadmin <<SQL0
spool delsubrep.log

set echo on

begin
DBMS_CAPTURE_ADM.STOP_CAPTURE(capture_name => 'SUB_STREAM_CAPTURE'); 
DBMS_PROPAGATION_ADM.Stop_PROPAGATION( propagation_name => 'SUB_STREAM_PROPAGATE');
end;
/
begin
DBMS_PROPAGATION_ADM.DROP_PROPAGATION(
  propagation_name      => 'SUB_STREAM_PROPAGATE',
  drop_unused_rule_sets => TRUE);
END;
/
begin
DBMS_CAPTURE_ADM.DROP_CAPTURE(
   capture_name          => 'SUB_STREAM_CAPTURE',
   drop_unused_rule_sets => TRUE);

END;
/
begin
DBMS_STREAMS_ADM.REMOVE_QUEUE(
    queue_name              => 'STREAMADMIN.SUB_STREAMS_QUEUE',
    cascade                 => FALSE,
    drop_unused_queue_table => TRUE);
END;
/

conn streamadmin/streamadmin@ale
begin
DBMS_APPLY_ADM.STOP_APPLY(apply_name => 'SUB_STREAM_APPLY'); 
end;
/

exec DBMS_APPLY_ADM.DELETE_ALL_ERRORS(apply_name=>'SUB_STREAM_APPLY');
/

begin
DBMS_APPLY_ADM.DROP_APPLY(
apply_name => 'SUB_STREAM_APPLY',
drop_unused_rule_sets  =>  TRUE ); 
end;
/

begin
DBMS_STREAMS_ADM.REMOVE_QUEUE(
    queue_name              => 'STREAMADMIN.SUB_STREAMS_QUEUE',
    cascade                 => FALSE,
    drop_unused_queue_table => TRUE);
END;
/

spool off
SQL0
fi