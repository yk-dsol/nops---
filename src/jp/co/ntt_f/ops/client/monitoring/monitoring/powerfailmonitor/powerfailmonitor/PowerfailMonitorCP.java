package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 停電監視受取パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 浅野 智博 初版
 */
public class PowerfailMonitorCP implements IPowerfailMonitorCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 表示区分です。
     */
    private int type = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMonitorCP() {
    }

    /**
     * <p>[概 要] 表示区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示区分
     */
    public int getType() {

        return type;
    }

    /**
     * <p>[概 要] 表示区分を設定します。</p>
     * <p>[詳 細] メニューインジケータからの起動時は TYPE_MENU ,
     *            監視情報管理からの起動時は TYPE_MONITOR ,
     *            を設定してください。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newType 表示区分
     */
    public void setType(int newType) {

        type = newType;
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
        sb.append("type = ");
        sb.append(type);
        return sb.toString();
    }
}

/*
 * $Log: PowerfailMonitorCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */