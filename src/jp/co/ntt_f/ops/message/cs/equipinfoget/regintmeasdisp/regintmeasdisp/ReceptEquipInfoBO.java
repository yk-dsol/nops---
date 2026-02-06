package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 収容設備情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ReceptEquipInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReceptEquipInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 階層種別1です。
     */
    public static final int CLASS_TYPE_1 = 1;

    /**
     * 階層種別2です。
     */
    public static final int CLASS_TYPE_2 = 2;

    /**
     * 階層種別3です。
     */
    public static final int CLASS_TYPE_3 = 3;

    /**
     * 階層種別4です。
     */
    public static final int CLASS_TYPE_4 = 4;

    /**
     * 階層種別5です。
     */
    public static final int CLASS_TYPE_5 = 5;

    /**
     * 階層種別6です。
     */
    public static final int CLASS_TYPE_6 = 6;

    /**
     * 階層種別7です。
     */
    public static final int CLASS_TYPE_7 = 7;

    /**
     * 階層種別8です。
     */
    public static final int CLASS_TYPE_8 = 8;

    /**
     * 階層種別9です。
     */
    public static final int CLASS_TYPE_9 = 9;

    /**
     * 階層種別10です。
     */
    public static final int CLASS_TYPE_10 = 10;

    /**
     * 階層種別11です。
     */
    public static final int CLASS_TYPE_11 = 11;

    /**
     * 階層種別12です。
     */
    public static final int CLASS_TYPE_12 = 12;

    /**
     * 階層種別13です。
     */
    public static final int CLASS_TYPE_13 = 13;

    /**
     * 階層種別14です。
     */
    public static final int CLASS_TYPE_14 = 14;

    /**
     * 階層種別15です。
     */
    public static final int CLASS_TYPE_15 = 15;

    /**
     * 階層種別16です。
     */
    public static final int CLASS_TYPE_16 = 16;

    /**
     * 階層種別17です。
     */
    public static final int CLASS_TYPE_17 = 17;

    /**
     * 階層種別18です。
     */
    public static final int CLASS_TYPE_18 = 18;

    /**
     * 階層種別19です。
     */
    public static final int CLASS_TYPE_19 = 19;

    /**
     * 階層種別20です。
     */
    public static final int CLASS_TYPE_20 = 20;

    /**
     * 階層種別21です。
     */
    public static final int CLASS_TYPE_21 = 21;

    /**
     * 階層種別22です。
     */
    public static final int CLASS_TYPE_22 = 22;

    /**
     * 階層種別です。
     */
    private int classType;

    /**
     * センタ接続装置情報です。
     */
    private EquipInfoBO centerConnectEquipInfoBO;

    /**
     * 情報転送装置情報です。
     */
    private EquipInfoBO infoTransEquipInfoBO;

    /**
     * 情報転送装置ユニット情報です。
     */
    private EquipInfoBO infoTransEquipUnitInfoBO;

    /**
     * 監視装置情報です。
     */
    private EquipInfoBO monitorEquipInfoBO;

    /**
     * 簡易ＲＥ情報です。
     */
    private EquipInfoBO bkupREInfoBO;

    /**
     * 表示装置情報です。
     */
    private DispEquipInfoBO dispEquipInfoBO;


    /**
     * <p>[概 要] 階層種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 階層種別
     */
    public int getClassType() {

        return classType;
    }


    /**
     * <p>[概 要] 階層種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newClassType 階層種別
     */
    public void setClassType(int newClassType) {

        classType = newClassType;
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReceptEquipInfoBO() {

    }


    /**
     * <p>[概 要] センタ接続装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置情報
     */
    public EquipInfoBO getCenterConnectEquipInfoBO() {

        return centerConnectEquipInfoBO;
    }


    /**
     * <p>[概 要] センタ接続装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterConnectEquipInfoBO センタ接続装置情報
     */
    public void setCenterConnectEquipInfoBO(
        EquipInfoBO newCenterConnectEquipInfoBO) {

        centerConnectEquipInfoBO = newCenterConnectEquipInfoBO;
    }


    /**
     * <p>[概 要] 表示装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示装置情報
     */
    public DispEquipInfoBO getDispEquipInfoBO() {

        return dispEquipInfoBO;
    }


    /**
     * <p>[概 要] 表示装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDispEquipInfoBO 表示装置情報
     */
    public void setDispEquipInfoBO(DispEquipInfoBO newDispEquipInfoBO) {

        dispEquipInfoBO = newDispEquipInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置情報
     */
    public EquipInfoBO getInfoTransEquipInfoBO() {

        return infoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipInfoBO 情報転送装置情報
     */
    public void setInfoTransEquipInfoBO(EquipInfoBO newInfoTransEquipInfoBO) {

        infoTransEquipInfoBO = newInfoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置ユニット情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ユニット情報
     */
    public EquipInfoBO getInfoTransEquipUnitInfoBO() {

        return infoTransEquipUnitInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置ユニット情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipUnitInfoBO 情報転送装置ユニット情報
     */
    public void setInfoTransEquipUnitInfoBO(
        EquipInfoBO newInfoTransEquipUnitInfoBO) {

        infoTransEquipUnitInfoBO = newInfoTransEquipUnitInfoBO;
    }


    /**
     * <p>[概 要] 監視装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置情報
     */
    public EquipInfoBO getMonitorEquipInfoBO() {

        return monitorEquipInfoBO;
    }


    /**
     * <p>[概 要] 簡易ＲＥ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易ＲＥ情報
     */
    public EquipInfoBO getBkupREInfoBO() {

        return bkupREInfoBO;
    }


    /**
     * <p>[概 要] 簡易ＲＥ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkupREInfoBO 簡易ＲＥ情報
     */
    public void setBkupREInfoBO(EquipInfoBO newBkupREInfoBO) {

        bkupREInfoBO = newBkupREInfoBO;
    }


    /**
     * <p>[概 要] 監視装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorEquipInfoBO 監視装置情報
     */
    public void setMonitorEquipInfoBO(EquipInfoBO newMonitorEquipInfoBO) {

        monitorEquipInfoBO = newMonitorEquipInfoBO;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("classType = ");
        sb.append(classType);
        sb.append(", centerConnectEquipInfoBO = {");
        sb.append(centerConnectEquipInfoBO);
        sb.append("}, infoTransEquipInfoBO = {");
        sb.append(infoTransEquipInfoBO);
        sb.append("}, infoTransEquipUnitInfoBO = {");
        sb.append(infoTransEquipUnitInfoBO);
        sb.append("}, monitorEquipInfoBO = {");
        sb.append(monitorEquipInfoBO);
        sb.append("}, bkupREInfoBO = {");
        sb.append(bkupREInfoBO);
        sb.append("}, dispEquipInfoBO = {");
        sb.append(dispEquipInfoBO);
        sb.append("}");
        return sb.toString();
    }
}

/*
 * $Log: ReceptEquipInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */