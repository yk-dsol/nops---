package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] テーブル表示処理を非同期で行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public final class SupportInfoListTableUpdThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoListTableUpdThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 一覧表示用リストデータです。
     */
    private List listData = null;

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportInfoListTableUpdThread.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 処理中ダイアログの親フレーム
     * @param listData 明細行表示データ
     */
    public SupportInfoListTableUpdThread(AbstractFrame parentFrame, List listData) {
        super(parentFrame);
        // プライオリティを下げます
        super.setPriority(4);
        // 明細行表示用のデータを格納します。
        this.listData = listData;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("対応情報一覧表示：テーブル表示を非同期で行う為のスレッド開始");
        }

        // 対応情報一覧表示テーブルを更新
        ((AbstractSupportInfoListCL) this.getParentFrame()).showTableData(listData);

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("対応情報一覧表示：テーブル表示を非同期で行う為のスレッド終了");
        }
    }

}

/*
 * $Log: SupportInfoListTableUpdThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */