package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.util.HashSet;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備状態管理機能でSQLを実行する際のキー情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class EquipStatSrchKeyBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatSrchKeyBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 検索キーとなる情報転送装置IDのセットです。
     */
    private HashSet xferIdSet = null;

    /**
     * 検索キーとなる監視装置IDのセットです。
     */
    private HashSet sotiIdSet = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipStatSrchKeyBO() {
    }


    /**
     * <p>[概 要] 情報転送装置IDセットを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置IDセット
     */
    public HashSet getXferIdSet() {
        return xferIdSet;
    }

    /**
     * <p>[概 要] 情報転送装置IDセットを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferIdSet 情報転送装置IDセット
     */
    public void setXferIdSet(HashSet newXferIdSet) {
        xferIdSet = newXferIdSet;
    }

    /**
     * <p>[概 要] 監視装置IDセットを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置IDセット
     */
    public HashSet getSotiIdSet() {
        return sotiIdSet;
    }

    /**
     * <p>[概 要] 監視装置IDセットを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdSet 監視装置IDセット
     */
    public void setSotiIdSet(HashSet newSotiIdSet) {
        sotiIdSet = newSotiIdSet;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("EquipStatSrchKeyBO = [");
        sb.append("xferIdSet = ");
        sb.append(xferIdSet);
        sb.append(", sotiIdSet = ");
        sb.append(sotiIdSet);
        sb.append("]");

        return new String(sb);
    }

}

/*
 * $Log: EquipStatSrchKeyBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
