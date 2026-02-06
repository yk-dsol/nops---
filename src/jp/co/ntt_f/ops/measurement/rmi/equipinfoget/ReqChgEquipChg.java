package jp.co.ntt_f.ops.measurement.rmi.equipinfoget;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;

/**
 * <p>[概 要] 定時計測採取設備変更要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class ReqChgEquipChg extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqChgEquipChg.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定時計測スケジュール ID です。
     */
    private String teijiScheId;

    /**
     * 要求設備数です。
     */
    private String reqEquipNum;

    /**
     * 要求状態フラグです。
     */
    private String[] yokyuPosFlg;

    /**
     * 監視装置 ID です。
     */
    private String[] sotiId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqChgEquipChg() {
    }

    /**
     * <p>[概 要] 定時計測スケジュール ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュール ID
     */
    public String getTeijiScheId() {
        return teijiScheId;
    }

    /**
     * <p>[概 要] 要求設備数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求設備数
     */
    public String getReqEquipNum() {
        return reqEquipNum;
    }

    /**
     * <p>[概 要] 要求状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求状態フラグ
     */
    public String[] getYokyuPosFlg() {
        return yokyuPosFlg;
    }

    /**
     * <p>[概 要] 監視装置 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置 ID
     */
    public String[] getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 定時計測スケジュール ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュール ID
     */
    public void setTeijiScheId(String newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    /**
     * <p>[概 要] 要求設備数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqEquipNum 要求設備数
     */
    public void setReqEquipNum(String newReqEquipNum) {
        reqEquipNum = newReqEquipNum;
    }

    /**
     * <p>[概 要] 要求状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYokyuPosFlg 要求状態フラグ
     */
    public void setYokyuPosFlg(String[] newYokyuPosFlg) {
        yokyuPosFlg = newYokyuPosFlg;
    }

    /**
     * <p>[概 要] 監視装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置 ID
     */
    public void setSotiId(String[] newSotiId) {
        sotiId = newSotiId;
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

        sb.append(super.toString());
        sb.append(", teijiScheId = ");
        sb.append(teijiScheId);
        sb.append(", reqEquipNum = ");
        sb.append(reqEquipNum);
        sb.append(", yokyuPosFlg = ");

        if (yokyuPosFlg != null) {
            int length = yokyuPosFlg.length;
            sb.append("{");
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(yokyuPosFlg[i]);
            }
            sb.append("}");
        } else {
            sb.append(yokyuPosFlg);
        }

        sb.append(", sotiId = ");
        if (sotiId != null) {
            int length = sotiId.length;
            sb.append("{");
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(sotiId[i]);
            }
            sb.append("}");
        } else {
            sb.append(sotiId);
        }

        return new String(sb);

    }

}

/*
 * $Log: ReqChgEquipChg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
