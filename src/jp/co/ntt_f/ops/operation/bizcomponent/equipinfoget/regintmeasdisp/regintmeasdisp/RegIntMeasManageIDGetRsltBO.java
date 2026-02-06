package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測管理ＩＤ取得処理結果です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class RegIntMeasManageIDGetRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasManageIDGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ステータスです。
     */
    private int stat = NullValueConstants.INT_NULL;

    /**
     * エラー内容です。
     */
    private int errorNaiyo = NullValueConstants.INT_NULL;

    /**
     * 対象情報転送装置数です。
     */
    private int num = NullValueConstants.INT_NULL;

    /**
     * ID取得処理結果です。
     */
    private int[] idGetRslt;

    /**
     * 定間隔計測管理IDです。
     */
    private long[] teikanKid;

    /**
     * 情報転送装置IDです。
     */
    private String[] xferId;

    /**
     * 監視装置IDです。
     */
    private String[] sotiId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasManageIDGetRsltBO() {

    }

    /**
     * <p>[概 要] 対象情報転送装置数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対象情報転送装置数
     */
    public int getNum() {

        return num;
    }

    /**
     * <p>[概 要] 対象情報転送装置数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNum 対象情報転送装置数
     */
    public void setNum(int newNum) {

        num = newNum;
    }

    /**
     * <p>[概 要] ステータスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータス
     */
    public int getStat() {

        return stat;
    }

    /**
     * <p>[概 要] ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStat ステータス
     */
    public void setStat(int newStat) {

        stat = newStat;
    }

    /**
     * <p>[概 要] エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public int getErrorNaiyo() {

        return errorNaiyo;
    }

    /**
     * <p>[概 要] エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrorNaiyo エラー内容
     */
    public void setErrorNaiyo(int newErrorNaiyo) {

        errorNaiyo = newErrorNaiyo;
    }

    /**
     * <p>[概 要] ID取得処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ID取得処理結果
     */
    public int[] getIdGetRslt() {

        return idGetRslt;
    }

    /**
     * <p>[概 要] ID取得処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIdGetRslt ID取得処理結果
     */
    public void setIdGetRslt(int[] newIdGetRslt) {

        idGetRslt = newIdGetRslt;
    }

    /**
     * <p>[概 要] 定間隔計測管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ID
     */
    public long[] getTeikanKid() {

        return teikanKid;
    }

    /**
     * <p>[概 要] 定間隔計測管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikanKid 定間隔計測管理ID
     */
    public void setTeikanKid(long[] newTeikanKid) {

        teikanKid = newTeikanKid;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String[] getXferId() {

        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(String[] newXferId) {

        xferId = newXferId;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String[] getSotiId() {

        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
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
        sb.append("stat = ");
        sb.append(stat);
        sb.append(", errorNaiyo = ");
        sb.append(errorNaiyo);
        sb.append(", num = ");
        sb.append(num);

        sb.append(", idGetRslt = ");
        if (idGetRslt != null) {
            sb.append("{");
            for (int i = 0; i < idGetRslt.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = {");
                sb.append(idGetRslt[i]);
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(idGetRslt);
        }
        sb.append(", teikanKid = ");
        if (teikanKid != null) {
            sb.append("{");
            for (int i = 0; i < teikanKid.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = {");
                sb.append(teikanKid[i]);
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(teikanKid);
        }
        sb.append(", xferId = ");
        if (xferId != null) {
            sb.append("{");
            for (int i = 0; i < xferId.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = {");
                sb.append(xferId[i]);
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(xferId);
        }
        sb.append(", sotiId = ");
        if (sotiId != null) {
            sb.append("{");
            for (int i = 0; i < sotiId.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = {");
                sb.append(sotiId[i]);
                sb.append("}");
            }
            sb.append("}");
        } else {
            sb.append(sotiId);
        }

        return sb.toString();

    }
}

/*
 * $Log: RegIntMeasManageIDGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */