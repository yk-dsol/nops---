package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 初期情報取結果電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class EquipStatCompareInitInfoGetRsltMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatCompareInitInfoGetRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設備・号器情報件数です。
     */
    private int equipInfoKensu = NullValueConstants.INT_NULL;

    /**
     * 設備・号器情報です。
     */
    private EquipInfoGetRsltBO[] equipInfo;

    /**
     * 警報スナップ情報件数です。
     */
    private int alarmSnapInfoKensu = NullValueConstants.INT_NULL;

    /**
     * 警報スナップ情報です。
     */
    private AlarmSnapInfoGetRsltBO[] alarmSnapInfo;

    /**
     * 計測スナップ情報件数です。
     */
    private int measSnapInfoKensu = NullValueConstants.INT_NULL;

    /**
     * 計測スナップ情報です。
     */
    private MeasSnapInfoGetRsltBO[] measSnapInfo;

    /**
     * 運転時間スナップ情報件数です。
     */
    private int opeTimeSnapInfoKensu = NullValueConstants.INT_NULL;

    /**
     * 運転時間スナップ情報です。
     */
    private OpeTimeSnapInfoGetRsltBO[] opeTimeSnapInfo;

    /**
     * 設備群リスト件数です。
     */
    private int equipGroupListInfoKensu = NullValueConstants.INT_NULL;

    /**
     * 設備群リスト情報です。
     */
    private EquipGroupListInfoBO[] equipGroupListInfo;

    /**
     * フロアリスト件数です。
     */
    private int floorListInfoKensu = NullValueConstants.INT_NULL;

    /**
     * フロアリスト情報です。
     */
    private FloorListInfoBO[] floorListInfo;

    /**
     * 資産管理会社リスト件数です。
     */
    private int asstManageCOListInfoKensu = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社リスト情報です。
     */
    private AsstManageCOListInfoBO[] asstManageCOListInfo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatCompareInitInfoGetRsltMsgBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public EquipStatCompareInitInfoGetRsltMsgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 設備・号器情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器情報件数
     */
    public int getEquipInfoKensu() {
        return equipInfoKensu;
    }

    /**
     * <p>[概 要] 設備・号器情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipKensu 設備・号器情報件数
     */
    public void setEquipInfoKensu(int newEquipKensu) {
        equipInfoKensu = newEquipKensu;
    }

    /**
     * <p>[概 要] 設備・号器情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器情報
     */
    public EquipInfoGetRsltBO[] getEquipInfo() {
        return equipInfo;
    }

    /**
     * <p>[概 要] 設備・号器情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipInfo 設備・号器情報
     */
    public void setEquipInfo(EquipInfoGetRsltBO[] newEquipInfo) {
        equipInfo = newEquipInfo;
    }

    /**
     * <p>[概 要] 警報スナップ情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報スナップ情報件数
     */
    public int getAlarmSnapInfoKensu() {
        return alarmSnapInfoKensu;
    }

    /**
     * <p>[概 要] 警報スナップ情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmSnapInfoKensu 警報スナップ情報件数
     */
    public void setAlarmSnapInfoKensu(int newAlarmSnapInfoKensu) {
        alarmSnapInfoKensu = newAlarmSnapInfoKensu;
    }

    /**
     * <p>[概 要] 警報スナップ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報スナップ情報
     */
    public AlarmSnapInfoGetRsltBO[] getAlarmSnapInfo() {
        return alarmSnapInfo;
    }

    /**
     * <p>[概 要] 警報スナップ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmSnapInfo 警報スナップ情報
     */
    public void setAlarmSnapInfo(AlarmSnapInfoGetRsltBO[] newAlarmSnapInfo) {
        alarmSnapInfo = newAlarmSnapInfo;
    }

    /**
     * <p>[概 要] 計測スナップ情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測スナップ情報件数
     */
    public int getMeasSnapInfoKensu() {
        return measSnapInfoKensu;
    }

    /**
     * <p>[概 要] 計測スナップ情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasSnapInfoKensu 計測スナップ情報件数
     */
    public void setMeasSnapInfoKensu(int newMeasSnapInfoKensu) {
        measSnapInfoKensu = newMeasSnapInfoKensu;
    }

    /**
     * <p>[概 要] 計測スナップ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測スナップ情報
     */
    public MeasSnapInfoGetRsltBO[] getMeasSnapInfo() {
        return measSnapInfo;
    }

    /**
     * <p>[概 要] 計測スナップ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMeasSnapInfo 計測スナップ情報
     */
    public void setMeasSnapInfo(MeasSnapInfoGetRsltBO[] newMeasSnapInfo) {
        measSnapInfo = newMeasSnapInfo;
    }

    /**
     * <p>[概 要] 運転時間スナップ情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転時間スナップ情報件数
     */
    public int getOpeTimeSnapInfoKensu() {
        return opeTimeSnapInfoKensu;
    }

    /**
     * <p>[概 要] 運転時間スナップ情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeTimeSnapInfoKensu 運転時間スナップ情報件数
     */
    public void setOpeTimeSnapInfoKensu(int newOpeTimeSnapInfoKensu) {
        opeTimeSnapInfoKensu = newOpeTimeSnapInfoKensu;
    }

    /**
     * <p>[概 要] 運転時間スナップ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転時間スナップ情報
     */
    public OpeTimeSnapInfoGetRsltBO[] getOpeTimeSnapInfo() {
        return opeTimeSnapInfo;
    }

    /**
     * <p>[概 要] 運転時間スナップ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpeTimeSnapInfo 運転時間スナップ情報
     */

    public void setOpeTimeSnapInfo(OpeTimeSnapInfoGetRsltBO[] newOpeTimeSnapInfo) {
        opeTimeSnapInfo = newOpeTimeSnapInfo;
    }

    /**
     * <p>[概 要] 設備群リスト情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群リスト情報件数
     */
    public int getEquipGroupListInfoKensu() {
        return equipGroupListInfoKensu;
    }

    /**
     * <p>[概 要] 設備群リスト情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipGroupListInfoKensu 設備群リスト情報件数
     */
    public void setEquipGroupListInfoKensu(int newEquipGroupListInfoKensu) {
        equipGroupListInfoKensu = newEquipGroupListInfoKensu;
    }

    /**
     * <p>[概 要] 設備群リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群リスト情報
     */
    public EquipGroupListInfoBO[] getEquipGroupListInfo() {
        return equipGroupListInfo;
    }

    /**
     * <p>[概 要] 設備群リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipGroupListInfo 設備群リスト情報
     */
    public void setEquipGroupListInfo(EquipGroupListInfoBO[] newEquipGroupListInfo) {
        equipGroupListInfo = newEquipGroupListInfo;
    }

    /**
     * <p>[概 要] フロアリスト情報件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアリスト情報件数
     */
    public int getFloorListInfoKensu() {
        return floorListInfoKensu;
    }

    /**
     * <p>[概 要] フロアリスト情報件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorListInfoKensu フロアリスト情報件数
     */
    public void setFloorListInfoKensu(int newFloorListInfoKensu) {
        floorListInfoKensu = newFloorListInfoKensu;
    }

    /**
     * <p>[概 要] フロアリスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアリスト情報
     */
    public FloorListInfoBO[] getFloorListInfo() {
        return floorListInfo;
    }

    /**
     * <p>[概 要] フロアリスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorListInfo フロアリスト情報
     */
    public void setFloorListInfo(FloorListInfoBO[] newFloorListInfo) {
        floorListInfo = newFloorListInfo;
    }

    /**
     * <p>[概 要] 資産管理会社リスト件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社リスト情報件数
     */
    public int getAsstManageCOListInfoKensu() {
        return asstManageCOListInfoKensu;
    }

    /**
     * <p>[概 要] 資産管理会社リスト件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAsstManageCOListInfoKensu 資産管理会社リスト件数
     */
    public void setAsstManageCOListInfoKensu(int newAsstManageCOListInfoKensu) {
        asstManageCOListInfoKensu = newAsstManageCOListInfoKensu;
    }

    /**
     * <p>[概 要] 資産管理会社リスト情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社リスト情報
     */
    public AsstManageCOListInfoBO[] getAsstManageCOListInfo() {
        return asstManageCOListInfo;
    }

    /**
     * <p>[概 要] 資産管理会社リスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAsstManageCOListInfo 資産管理会社リスト情報
     */
    public void setAsstManageCOListInfo(AsstManageCOListInfoBO[] newAsstManageCOListInfo) {
        asstManageCOListInfo = newAsstManageCOListInfo;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", equipInfoKensu = ");
        sb.append(equipInfoKensu);
        sb.append(", equipInfo = {");
        for (int i = 0; i < equipInfoKensu; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append(equipInfo[i].toString());
        }
        sb.append("}, alarmSnapInfoKensu = ");
        sb.append(alarmSnapInfoKensu);
        sb.append(", alarmSnapInfo = {");
        for (int i = 0; i < alarmSnapInfoKensu; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append(alarmSnapInfo[i].toString());
        }
        sb.append("}, measSnapInfoKensu = ");
        sb.append(measSnapInfoKensu);
        sb.append(", measSnapInfo = {");
        for (int i = 0; i < measSnapInfoKensu; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append(measSnapInfo[i].toString());
        }
        sb.append("}, opeTimeSnapInfoKensu = ");
        sb.append(opeTimeSnapInfoKensu);
        sb.append(", opeTimeSnapInfo = {");
        for (int i = 0; i < opeTimeSnapInfoKensu; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append(opeTimeSnapInfo[i].toString());
        }
        sb.append("}, equipGroupListInfoKensu = ");
        sb.append(equipGroupListInfoKensu);
        sb.append(", equipGroupListInfo = {");
        for (int i = 0; i < equipGroupListInfoKensu; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append(equipGroupListInfo[i].toString());
        }
        sb.append("}, floorListInfoKensu = ");
        sb.append(floorListInfoKensu);
        sb.append(", floorListInfo = {");
        for (int i = 0; i < floorListInfoKensu; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append(floorListInfo[i].toString());
        }
        sb.append("}, asstManageCOListInfoKensu = ");
        sb.append(asstManageCOListInfoKensu);
        sb.append(", asstManageCOListInfo = {");
        for (int i = 0; i < asstManageCOListInfoKensu; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[" + i + "] = ");
            sb.append(asstManageCOListInfo[i].toString());
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: EquipStatCompareInitInfoGetRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
