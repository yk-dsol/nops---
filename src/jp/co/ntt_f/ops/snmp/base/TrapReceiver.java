package jp.co.ntt_f.ops.snmp.base;

import java.util.Date;
import java.util.Vector;

import com.adventnet.snmp.beans.SnmpTrapReceiver;
import com.adventnet.snmp.beans.TrapEvent;
import com.adventnet.snmp.beans.TrapListener;
import com.adventnet.snmp.snmp2.SnmpAPI;
import com.adventnet.snmp.snmp2.SnmpException;
import com.adventnet.snmp.snmp2.SnmpOID;
import com.adventnet.snmp.snmp2.SnmpPDU;
import com.adventnet.snmp.snmp2.SnmpVar;
import com.adventnet.snmp.snmp2.SnmpVarBind;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] Trapを受信するクラスです。</p>
 * <p>[詳 細] Trap受信時にTrap受信情報を作成します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, AdventNet SNMP API 4</p>
 * <p>[履 歴] 2006/01/26 CWK2-0084PT, CWK2-0087PT 対応。<br>
 *            CWK2-0188PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/06/20 重井 真 CWK2-0188PT2 バグ対応
 */
public class TrapReceiver implements TrapListener {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrapReceiver.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Trap を受信するポート番号のデフォルト値です。
     */
    public static final int DEFAULT_TRAP_PORT = 162;

    /**
     * Trap処理クラスです。
     */
    private ITrap trap;

    /**
     * Trap を受信するオブジェクトです。
     */
    private SnmpTrapReceiver trapReceiver;

    /**
     * <p>[概 要] 当クラスの初期処理です。</p>
     * <p>[詳 細] SNMP Trap の受信を開始します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTrap 業務側Trap処理クラス
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(ITrap newTrap) throws ComwareAppInitFinException {

        SnmpTrapReceiver newTrapReceiver = new SnmpTrapReceiver();
        //CWK2-0188PT2 追加開始
        newTrapReceiver.setTrapAuthEnable(false);
        newTrapReceiver.setCommunityAuthEnable(false);
        //CWK2-0188PT2 追加終了

        // SnmpConfigMap より Trap を受信する際のコミュニティを取得し設定する
        String community = SnmpConfigMap.get(SnmpConfigMap.TRAP_COMMUNITY);

        //CWK2-0188PT2 修正開始
        //if ((community != null) && (community.length() > 0)) {
        //    newTrapReceiver.setCommunity(community);
        //}
        if ((community == null) || (community.length() == 0)) {
            community = "public";
        }

        newTrapReceiver.setCommunity(community);
        //CWK2-0188PT2 修正終了

        // Trap リスナを設定する
        newTrapReceiver.addTrapListener(this);

        // SnmpConfigMap で Trap を受信するポート番号が指定されている場合は
        // そのポート番号を、そうでなければ Well-Known Port を Trap を
        // 受信するポート番号とする
        String trapPortText = SnmpConfigMap.get(SnmpConfigMap.TRAP_PORT);
        int trapPort = DEFAULT_TRAP_PORT;

        if ((trapPortText != null) && (trapPortText.length() > 0)) {
            trapPort = Integer.parseInt(trapPortText);
        }

        // Trap 受信を開始する
        try {
            newTrapReceiver.setPortWithExceptionMsg(trapPort);
        } catch (SnmpException snmpEx) {
            throw new ComwareAppInitFinException(snmpEx, snmpEx.getMessage());
        }

        this.trapReceiver = newTrapReceiver;

        // Trap処理クラスを設定する
        this.trap = newTrap;

    }

    /**
     * <p>[概 要] 当クラスの終了処理です。</p>
     * <p>[詳 細] SNMP Trap の受信を終了します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void terminate() {

        // Trap 受信を終了する
        if (trapReceiver != null) {
            trapReceiver.removeTrapListener(this);
            trapReceiver.stop();
            trapReceiver = null;
        }

    }

    /**
     * <p>[概 要] Trap受信時に呼び出されます。</p>
     * <p>[詳 細] Trap受信情報を作成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param evt Trapイベント
     */
    public void receivedTrap(TrapEvent evt) {

        // 取得時間
        Date receiptTime = new Date();
        // IPアドレス取得
        String host = evt.getAgentAddress();

        // Trap受信情報作成
        InfoResponseBO response = new InfoResponseBO();
        // IPアドレス
        response.setIpAddress(host);
        // 時計情報
        response.setLastGetTime(receiptTime);

        // 受信した PDU を取得する
        SnmpPDU trapPdu = evt.getTrapPDU();

        // SNMPv1でない場合
        if (trapPdu.getCommand() != SnmpAPI.TRP_REQ_MSG) {
             InfoResponseDetailBO resdetail = new InfoResponseDetailBO();
             //処理結果
             resdetail.setSnmpErrorStatus(SnmpConfigMap.get(SnmpConfigMap.VERSION_ERROR));
             // Detailを設定
             response.setDetail(resdetail);
             // Trap情報要求機能へ引渡し
             trap.trapReceipt(response);
             return;
        }

        //CWK2-0188PT2 追加開始
        String trapCommunity = trapPdu.getCommunity();
        String receiverCommunity = trapReceiver.getCommunity();

        // コミュニティが不正な場合
        if ((trapCommunity == null) || (!trapCommunity.equals(receiverCommunity))) {
            // 例外
            Exception authEx = new Exception("コミュニティ不正(" + trapCommunity + ")");
            response.setStackException(authEx);

            InfoResponseDetailBO resdetail = new InfoResponseDetailBO();
            // 処理結果
            resdetail.setSnmpErrorStatus(SnmpConfigMap.get(SnmpConfigMap.OTHER_ERROR));
            // Detailを設定
            response.setDetail(resdetail);
            // Trap情報要求機能へ引渡し
            trap.trapReceipt(response);
            return;
        }
        //CWK2-0188PT2 追加終了

        // 受信した PDU から VariableBindings を取得する
        Vector v = trapPdu.getVariableBindings();
        int size = v.size();

        // もし VariableBindings が空でも最低限の結果を設定する
        if (size == 0) {
            InfoResponseDetailBO resdetail = new InfoResponseDetailBO();
            // PDUタイプ
            resdetail.setPduType(SnmpConfigMap.get(SnmpConfigMap.PDUTYPE_TRAP));
            // Enterprize
            resdetail.setEnterprize(trapPdu.getEnterprise().toString().substring(1));
            // Generic Trap Type
            resdetail.setGenericTrapType(String.valueOf(trapPdu.getTrapType()));
            // Specific Trap Type
            resdetail.setSpecificTrapType(String.valueOf(trapPdu.getSpecificType()));
            // Timestamp
            resdetail.setTimeStamp(String.valueOf(trapPdu.getUpTime()));
            // Detailを設定
            response.setDetail(resdetail);
        }

        // VariableBindings の数だけ応答詳細オブジェクトを生成する
        for (int i = 0; i < size; i++) {
            // VariableBinding から OID と OID Value を取得する
            SnmpVarBind varBind = (SnmpVarBind)v.get(i);
            SnmpOID snmpOid = varBind.getObjectID();
            SnmpVar snmpVar = varBind.getVariable();

            InfoResponseDetailBO resdetail = new InfoResponseDetailBO();
            // OID
            resdetail.setOid(snmpOid.toString().substring(1));
            // 取得内容
            resdetail.setOidValue(snmpVar.toString());
            // PDUタイプ
            resdetail.setPduType(SnmpConfigMap.get(SnmpConfigMap.PDUTYPE_TRAP));
            // Enterprize
            resdetail.setEnterprize(trapPdu.getEnterprise().toString().substring(1));
            // Generic Trap Type
            resdetail.setGenericTrapType(String.valueOf(trapPdu.getTrapType()));
            // Specific Trap Type
            resdetail.setSpecificTrapType(String.valueOf(trapPdu.getSpecificType()));
            // Timestamp
            resdetail.setTimeStamp(String.valueOf(trapPdu.getUpTime()));
            // Detailを設定
            response.setDetail(resdetail);
        }

        // Trap情報要求機能へ引渡し
        trap.trapReceipt(response);

    }

}

/*
 * $Log: TrapReceiver.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
