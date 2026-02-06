package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common;

import java.awt.Cursor;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;

/**
 * <p>[概 要] ウィザード抽象パネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/09 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/09 胡 佳平 初版
 */
public abstract class AbstractWizPanel extends BasePanel {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractWizPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ウィザード画面
     */
    protected AbstractWizardFrame wizCL = null;
    /**
     * 初期表示flagです。
     */
    protected boolean initFlg = true;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWizCL　簡易しきい値作成ウィザード画面
     */
    protected AbstractWizPanel(AbstractWizardFrame newWizCL) {
        super();
        wizCL = newWizCL;
    }
    /**
     * <p>[概 要] 初期表示flagを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return initFlg を戻します。
     */
    public boolean isInitFlg() {
        return initFlg;
    }
    /**
     * <p>[概 要] 他のパネルから、移動してきた、画面処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public abstract void dispPanel();
    /**
     * <p>[概 要] 「次へ」ボタン押下時、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public abstract void nextBtnActionPerfomced();

    /**
     * <p>[概 要] 「戻る」ボタン押下後、画面処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public abstract void previewActionPerfomced();

    /**
     * <p>[概 要] パネル初期生成を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected abstract void initPanel();
    /**
     * <p>[概 要] ウィザード画面のボタンの選択可能状態変更する、必要な判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ボタンを選択可能状態設定する</p>
     */
    protected abstract void chkPanel();

    /**
     * <p>[概 要] 操作を無効とし、マウスカーソルを砂時計表示にする</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void startProcessData() {
        // マウスポインタを砂時計に変更する
        wizCL.setCursor(new Cursor(Cursor.WAIT_CURSOR));
    }
    /**
     * <p>[概 要] 画面操作を有効とし、マウスカーソルを普通表示にする</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void endProcessData() {
        // マウスポインタをデフォルトに変更する
        wizCL.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
    }
    /**
     * <p>[概 要] サーバからの応答を受付を処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResMessage 取得結果BO
     */
    public abstract void recieveMessage(AbstractCsMessage newResMessage);

}

/*
 * $Log: AbstractWizPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
