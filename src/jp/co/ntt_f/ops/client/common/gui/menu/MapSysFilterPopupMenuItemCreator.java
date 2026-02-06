package jp.co.ntt_f.ops.client.common.gui.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;

// II-V1-5-7 追加行
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
// II-V1-5-7 削除行
//import jp.co.ntt_f.ops.client.common.util.misc.MapSysUtil;
//II-V1-5-7 追加開始
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//II-V1-5-7 追加終了

/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「地図情報」クリエイターです。</p>
 * <p>[詳 細] 地図情報メニューアイテムを
 *            <code>IMapInfoFilterMenuTarget</code> の <code>#canVisibleMapInfo()</code>
 *            より判定し作成します。
 *            対象が <code>IMapInfoFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「地図情報」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6</p>
 * <p>[履 歴] 2012/06/18 II-V1-5-7 変更</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @see IMapSysFilterMenuTarget
 */
public final class MapSysFilterPopupMenuItemCreator implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MapSysFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    // II-V1-5-7 追加開始
    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MapSysFilterPopupMenuItemCreator.class);
    // II-V1-5-7 追加終了

    /**
     * メニューアイテム「地図情報」表示対象です。
     */
    private IMapSysFilterMenuTarget target;

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        // 対象が地図情報のアイテム表示対象の場合
        if (newTarget != null && newTarget instanceof IMapSysFilterMenuTarget) {

            // メニューアイテム「地図情報」表示対象を設定
            this.target = (IMapSysFilterMenuTarget) newTarget;

            BaseMenuItem item = null;
            // メニューアイテム「地図情報」が表示可能な場合
            if (target.canVisibleMapInfo()) {

                // 地図情報画面の制限が無い為、引渡しパラメータのチェックはここでは行わない
                item = new BaseMenuItem("地図情報");
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        IMapSysCP mapInfoCP = target.getMapInfoCP();
                        // II-V1-5-7 変更開始
                        //MapSysUtil.mapSystemDisp(mapInfoCP.getBillId());
                        IExternalSystemUrlCallBack callBack =
                                                mapInfoCP.getExternalSystemUrlCallBack();
                        if (MHH.isDebug()) {
                            MHH.debug("保守支援Web・地図情報表示画面"
                                    + "（ポータルメニュー以外）起動要求処理開始"
                                    + "（他システム連携機能 Ｗｅｂ起動処理）");
                            MHH.debug("引継ぎ情報：ビルＩＤは"
                                    + mapInfoCP.getBillId() + "です。");
                        }

                        try {
                            int code =
                                SsoBrowserLauncher.launchMapInfo(mapInfoCP.getBillId());
                            if (callBack != null) {
                                // 返却されたコードを通知
                                callBack.callBackExternalSystemUrlCode(code);
                            }
                        } catch (Exception ex) {
                            if (callBack != null) {
                                // 例外を通知
                                callBack.callBackExternalSystemUrlException(ex);
                            }
                        }
                        if (MHH.isDebug()) {
                            MHH.debug("保守支援Web・地図情報表示画面"
                                    + "（ポータルメニュー以外）起動要求処理終了"
                                    + "（他システム連携機能 Ｗｅｂ起動処理）");
                        }
                        // II-V1-5-7 変更終了
                    }
                });

                return item;
            }
        }

        // 対象が地図情報のメニューアイテム表示対象外の場合
        return null;
    }
}

/*
 * $Log: MapSysFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */