package jp.co.ntt_f.ops.client.common.util.misc;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator.MenuIndicatorCL;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メニューインジケータの共通で使用する機能を提供します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/02/14 CWK2-0259PT 対応。
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p></p>
 * @author 千葉 哲也 初版  CWK2-0259PT バグ修正
 */
public class MenuIndicatorUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MenuIndicatorUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MenuIndicatorUtil.class);

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static MenuIndicatorUtil thisInstance = new MenuIndicatorUtil();

    /**
     * 東パスの初期ロードフラグです。
     */
    private boolean eastInitialLoadFlg = false;

    /**
     * 西パスの初期ロードフラグです。
     */
    private boolean westInitialLoadFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private MenuIndicatorUtil() { }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static MenuIndicatorUtil getInstance() {
        return thisInstance;
    }

    /**
     * <p>[概 要] 東パスの初期ロードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東パスの初期ロードフラグ
     */
    public boolean getEastInitialLoadFlg() {

        return eastInitialLoadFlg;
    }

    /**
     * <p>[概 要] 東パスの初期ロードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEastInitialLoadFlg 東パスの初期ロードフラグ
     */
    public void setEastInitialLoadFlg(boolean newEastInitialLoadFlg) {

        eastInitialLoadFlg = newEastInitialLoadFlg;
    }

    /**
     * <p>[概 要] 西パスの初期ロードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 西パスの初期ロードフラグ
     */
    public boolean getWestInitialLoadFlg() {

        return westInitialLoadFlg;
    }

    /**
     * <p>[概 要] 西パスの初期ロードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWestInitialLoadFlg 西パスの初期ロードフラグ
     */
    public void setWestInitialLoadFlg(boolean newWestInitialLoadFlg) {

        westInitialLoadFlg = newWestInitialLoadFlg;
    }
}

/*
 * $Log: MenuIndicatorUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */