from java.lang.Thread import *
import datetime
import sys
import socket

args = sys.argv

hostname = socket.gethostname()
ip = socket.gethostbyname(hostname)
user = "weblogic"
passwd = "weblogic999"
url = "t3://%s:7001" % ip

connect(user,passwd,url)

serverRuntime()

jmsdir = 'JMSRuntime/sv%s.jms/JMSServers/JmsServer%s/' % (hostname, hostname)

cd (jmsdir)

print "事前確認 再開(0)/休止(1)：",get('ConsumptionPaused')
print "JMS消費の再開を実施"

cmo.resumeConsumption()
print "再開(0)/休止(1)：",get('ConsumptionPaused')

exit()

