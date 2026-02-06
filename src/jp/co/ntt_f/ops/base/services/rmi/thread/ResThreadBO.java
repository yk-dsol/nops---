package jp.co.ntt_f.ops.base.services.rmi.thread;

import java.io.Serializable;
import java.util.List;

/**
 * <p>[概 要] スレッド監視の応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2011/7/15 システム正常性監視強化 新規</p>
 * <p>Copyright(c) 2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2011/7/15 東川佳弘 初版
 */
public class ResThreadBO implements Serializable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ResThreadBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ステータスです。
     */
    private String status = null;

    /**
     * スレッド情報を持つListです。
     */
    private List info = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ResThreadBO() {
    }

    /**
     * <p>[概 要] ステータスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ステータス
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * <p>[概 要] ステータスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStatus ステータス
     */
    public void setStatus(String newStatus) {
        this.status = newStatus;
    }

    /**
     * <p>[概 要] スレッド情報Listを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スレッド情報List
     */
    public List getInfo() {
        return this.info;
    }

    /**
     * <p>[概 要] スレッド情報Listを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfo スレッド情報List
     */
    public void setInfo(List newInfo) {
        this.info = newInfo;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されているスレッド情報Listの内容をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        if (info != null) {
            for (int i = 0; i < info.size(); i++) {
                sb.append(info.get(i));
                if (i != info.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return new String(sb);

    }

}

/*
 * $Log: ResThreadBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
