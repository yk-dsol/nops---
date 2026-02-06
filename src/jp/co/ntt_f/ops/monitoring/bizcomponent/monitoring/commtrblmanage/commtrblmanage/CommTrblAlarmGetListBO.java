package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.util.ArrayList;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
public final class CommTrblAlarmGetListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblAlarmGetListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 通信異常管理情報をコンテキストにマッピングする際のキーです。
     */
    static final String COMM_TRBL_ALARM_MSG_LIST_KEY = "COMM_TRBL_ALARM_MSG_LIST_KEY";

    /**
     * 通信異常警報情報リストです。
     */
    private ArrayList statChgMagList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public CommTrblAlarmGetListBO() {
    }

    /**
     * <p>[概 要] 通信異常警報情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return childBilId 通信異常警報情報リスト
     */
    public ArrayList getStatChgMagList() {
        return statChgMagList;
    }

    /**
     * <p>[概 要] 通信異常警報情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatChgMagList 通信異常警報情報リスト
     */
    public void setChildBilIdList(ArrayList newStatChgMagList) {
        statChgMagList = newStatChgMagList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{ ");
        if (statChgMagList.size() == 0) {
            sb.append("statChgMagList = null");
        }
        for (int i = 0; i < statChgMagList.size(); i++) {
            sb.append("statChgMagList[" + i + "]");
            sb.append(statChgMagList.get(i));
        }
        sb.append("}");

        return new String(sb);

    }
}

/*
 * $Log: CommTrblAlarmGetListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */