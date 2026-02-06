package jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;

/**
 * <p>[概 要] イベント履歴検索設定メニューアイテムクリエイターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <P>[履 歴] 2005/09/15 H0101-0023 対応。
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class EventHistorySrchFilterPopupMenuItemCreator implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 対象オブジェクトです。
     */
    private IEventHistoryFilterMenuTarget target;

    /**
     * 呼び出し元画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public EventHistorySrchFilterPopupMenuItemCreator() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 呼び出し元画面
     */
    public EventHistorySrchFilterPopupMenuItemCreator(AbstractFrame newParentFrame) {
        setParentFrame(newParentFrame);
    }

    /**
     * <P>[概 要] 親画面のフレームを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newParentFrame 呼び出し元画面
     */
    public void setParentFrame(AbstractFrame newParentFrame) {
        parentFrame = newParentFrame;

    }

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget instanceof IEventHistoryFilterMenuTarget) {
            // 対象がイベント履歴検索設定アイテム表示対象のとき

            this.target = (IEventHistoryFilterMenuTarget) newTarget;

            // ポップアップメニュー内に表示するアイテムのリスト
            ArrayList items = new ArrayList(2);

            // ビルメニューを作成
            if (target.canVisibleEventHistorySrchClOfBill()) {
                BaseMenuItem item = new BaseMenuItem("ビル");
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                doDisplayEventHistoryCL(target.getEventHistorySrchCpOfBill());
                            }
                        });
                    }
                });
                items.add(item);
            }

            // 設備メニューを作成
            if (target.canVisibleEventHistorySrchClOfEquip()) {
                BaseMenuItem item = new BaseMenuItem("設備");
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                doDisplayEventHistoryCL(target.getEventHistorySrchCpOfEquip());
                            }
                        });
                    }
                });
                items.add(item);
            }

            int size = items.size();
            if (size == 0) {
                return null;
            } else if (size == 1) {
                BaseMenuItem item = (BaseMenuItem) items.get(0);
                item.setText("イベント履歴");
                return item;
            } else {

                BaseMenu menu = new BaseMenu("イベント履歴");
                for (int i = 0; i < size; i++) {
                    menu.add((JMenuItem) items.get(i));
                }
                return menu;
            }
        }
        return null;
    }

    /**
     * <P>[概 要] 画面間パラメータを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newParameter 引渡しパラメータ
     */
    public void doDisplayEventHistoryCL(EventHistorySrchCP newParameter) {

        // 遷移元画面フラグを設定する
        newParameter.setGamenFlg(EventHistorySrchCP.FROM_OTHERS);
        // エラーメッセージ取得用
        String[] msgId = EventHistorySrchCL.getAlarmMessageId(newParameter.getGamenFlg());

        // イベント履歴のインスタンスの重複起動チェック
        if (msgId[0].length() > 0) {
            // 重複起動の有無確認。
            if (msgId[0].length() > 0) {
                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                BaseDialog alarmDialog = null;
                if (msgId[0].length() == 1) {
                    // 埋め込み文字列がない場合
                    alarmDialog = BaseDialog.createDialog(parentFrame, parentFrame.getTitle(), sdf
                            .format(new Date()), DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_WARNING, msgId[0]);
                } else {
                    // 埋め込み文字列がある場合
                    alarmDialog = BaseDialog.createDialog(parentFrame, parentFrame.getTitle(), sdf
                            .format(new Date()), DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_WARNING, msgId[0], new String[]{msgId[1]});
                }
                // ダイアログを表示します。
                alarmDialog.showDialog();
            }
        } else {
            // 重複起動していなければ
            EventHistorySrchCL frame = EventHistorySrchCL.getInstance();
            frame.receiveParameter(newParameter);
            frame.show();
            frame.toFront();
        }
    }
}

/*
 * $Log: EventHistorySrchFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
