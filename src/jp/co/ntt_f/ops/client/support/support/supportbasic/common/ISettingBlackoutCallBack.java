package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.util.Map;

/**
 * <p>[概 要] 記事等一括設定画面からパラメータを受けるためのインターフェースです。</p>
 * <p>[詳 細] 子画面から遷移パラメータを受ける処理を提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public interface ISettingBlackoutCallBack {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ISettingBlackoutCallBack.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 記事等一括設定画面からパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kijiInfoMap 記事等設定情報
     */
    void settingBlackoutCallBack(Map kijiInfoMap);
}

/*
 * $Log: ISettingBlackoutCallBack.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */