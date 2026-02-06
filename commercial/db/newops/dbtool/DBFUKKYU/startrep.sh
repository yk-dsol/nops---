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

Host=`hostname`
if [ $Host   = "ksedbs21" ]; then
sqlplus streamadmin/streamadmin <<SQL0 >startrep.log
@/newops/dbtool/DBFUKKYU/starteastrep.sql
SQL0
fi
if [ $Host   = "ksedbs22" ]; then
sqlplus streamadmin/streamadmin <<SQL0 >startrep.log
@/newops/dbtool/DBFUKKYU/starteastrep.sql
SQL0
fi

if [ $Host   = "kswdbs21" ]; then
sqlplus streamadmin/streamadmin <<SQL0 >startrep.log
@/newops/dbtool/DBFUKKYU/startwestrep.sql
SQL0
fi

if [ $Host   = "kswdbs22" ]; then
sqlplus streamadmin/streamadmin <<SQL0 >startrep.log
@/newops/dbtool/DBFUKKYU/startwestrep.sql
SQL0
fi
