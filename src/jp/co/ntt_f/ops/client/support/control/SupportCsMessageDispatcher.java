package jp.co.ntt_f.ops.client.support.control;

import jp.co.ntt_f.ops.client.base.control.AbstractCsMessageDispatcher;

/**
 * <p>[概 要] 対応業務 CS 間メッセージのディスパッチャーです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤充浩
 */
public final class SupportCsMessageDispatcher extends AbstractCsMessageDispatcher {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportCsMessageDispatcher.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static SupportCsMessageDispatcher thisInstance = new SupportCsMessageDispatcher();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SupportCsMessageDispatcher() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static SupportCsMessageDispatcher getInstance() {
        return thisInstance;
    }
}

/*
 * $Log: SupportCsMessageDispatcher.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
