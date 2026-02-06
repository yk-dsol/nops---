#
# Launcher script for recconect MeasurementStationpath 
#

if [ -f suspendMeasurementStationpath.sh ];then
	./suspendMeasurementStationpath.sh
else
	echo "[ERROR]suspendMeasurementStationpath.sh not exist."
	exit 1
fi

sleep 5

if [ -f resumeMeasurementStationpath.sh ];then
	./resumeMeasurementStationpath.sh
else
	echo "[ERROR]resumeMeasurementStationpath.sh not exist."
	exit 1
fi

