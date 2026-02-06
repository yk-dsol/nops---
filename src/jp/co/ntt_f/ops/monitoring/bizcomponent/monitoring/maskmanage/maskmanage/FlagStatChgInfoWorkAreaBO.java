package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] フラグ状態変更通知情報ワークエリアを表現します。</p>
 * <p>[詳 細] マスク管理機能で設定され、配信サーバに送信されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class FlagStatChgInfoWorkAreaBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FlagStatChgInfoWorkAreaBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * フラグ状態変更通知情報のリストです。
     */
    private ArrayList flgPosChgNoticeInfoList = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FlagStatChgInfoWorkAreaBO() {
    }


    /**
     * <p>[概 要] フラグ状態変更通知情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フラグ状態変更通知リスト
     */
    public ArrayList getFlgPosChgNoticeInfoList() {
        return flgPosChgNoticeInfoList;
    }

    /**
     * <p>[概 要] フラグ状態変更通知情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlgStatChgNoticeInfoList フラグ状態変更通知情報リスト
     */
    public void setFlgPosChgNoticeInfoList(
            ArrayList newFlgStatChgNoticeInfoList) {
        flgPosChgNoticeInfoList = newFlgStatChgNoticeInfoList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("FlagStatChgInfoWorkAreaBO = {");
        if (flgPosChgNoticeInfoList.size() == 0) {
            sb.append("flgPosChgNoticeInfoList = null");
        }
        for (int i = 0; i < flgPosChgNoticeInfoList.size(); i++) {
            sb.append("flgPosChgNoticeInfoList[" + i + "]");
            sb.append(flgPosChgNoticeInfoList.get(i));
            if (!(i == flgPosChgNoticeInfoList.size() - 1)) {
                sb.append(", ");
            }
        }
        sb.append("}");

        return new String(sb);
    }

}

/*
 * $Log: FlagStatChgInfoWorkAreaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
