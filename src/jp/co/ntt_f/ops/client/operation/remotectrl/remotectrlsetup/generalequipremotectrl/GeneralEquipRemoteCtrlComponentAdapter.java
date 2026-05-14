package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.awt.Component;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.Window;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.HashMap;

import javax.swing.JComponent;


/**
 * <p>[概 要] 一般設備遠隔制御画面のコンポーネントアダプターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8 WebLogic 14.1.2</p>
 * <p>[履 歴] 2026/03/06 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 竹村 昇丸 IV-V1-2-1 変更
 */
final class GeneralEquipRemoteCtrlComponentAdapter extends ComponentAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlComponentAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 遠隔制御装置実施テーブルと遠隔制御装置実施スクロールバーの差分です。
     */
    //IV-V1-2-1 修正行
    //private static final int SEIGYOTABLE_SEIGYOSCROLLBAR_DIFF = 20;
    private static final int SEIGYOTABLE_SEIGYOSCROLLBAR_DIFF = 41;

    /**
     * 遠隔制御装置実施テーブルとビル警報ラベルの差分です。
     */
    //IV-V1-2-1 修正行
    //private static final int SEIGYOTABLE_BILLKEIHOLBL_DIFF = 0;
    private static final int SEIGYOTABLE_BILLKEIHOLBL_DIFF = 21;

    /**
     * 遠隔制御装置実施テーブルとビル警報テーブルの差分です。
     */
    //IV-V1-2-1 修正行
    //private static final int SEIGYOTABLE_BILLKEIHOTABLE_DIFF = 25;
    private static final int SEIGYOTABLE_BILLKEIHOTABLE_DIFF = 46;

    /**
     * コンテントペインと閉じるボタンの差分です。
     */
    private static final int CONTENTPANE_CLOSEBTN_DIFF = 58;

    /**
     * コンテントペインとメッセージテキストフィールドの差分です。
     */
    private static final int CONTENTPANE_MSGTXTFLD_DIFF = 29;

    /**
     * 遠隔制御装置実施テーブルの最低描画の高さです。
     */
    //IV-V1-2-1 修正行
    //private static final int MIN_SEIGYOTABLE = 42;
    private static final int MIN_SEIGYOTABLE = 21;

    /**
     * ビル警報テーブルの最低描画の高さです。
     */
    //IV-V1-2-1 修正行
    //private static final int MIN_BILLKEIHOTABLE = 63;
    private static final int MIN_BILLKEIHOTABLE = 42;

    //IV-V1-2-1 追加開始
    /**
     * コンポーネント(遠隔制御装置実施前テーブルヘッダ)です。
     */
    static final String BEFORESEIGYOTABLEHEADER = "BEFORESEIGYOTABLEHEADER";
    //IV-V1-2-1 追加終了

    /**
     * コンポーネント(遠隔制御装置実施前テーブル)です。
     */
    static final String BEFORESEIGYOTABLE1 = "BEFORESEIGYOTABLE1";

    /**
     * コンポーネント(遠隔制御装置実施前テーブル・ダブルバッファリング用)です。
     */
    static final String BEFORESEIGYOTABLE2 = "BEFORESEIGYOTABLE2";

    //IV-V1-2-1 追加開始
    /**
     * コンポーネント(遠隔制御装置実施後テーブルヘッダ)です。
     */
    static final String AFTERSEIGYOTABLEHEADER = "AFTERSEIGYOTABLEHEADER";
    //IV-V1-2-1 追加終了

    /**
     * コンポーネント(遠隔制御装置実施後テーブル)です。
     */
    static final String AFTERSEIGYOTABLE1 = "AFTERSEIGYOTABLE1";

    /**
     * コンポーネント(遠隔制御装置実施後テーブル・ダブルバッファリング用)です。
     */
    static final String AFTERSEIGYOTABLE2 = "AFTERSEIGYOTABLE2";

    /**
     * コンポーネント(遠隔制御装置実施スクロールバー)です。
     */
    static final String SEIGYOSCROLLBAR = "SEIGYOSCROLLBAR";

    /**
     * コンポーネント(ビル警報ラベル)です。
     */
    static final String BILLKEIHOLBL = "BILLKEIHOLBL";

    //IV-V1-2-1 追加開始
    /**
     * コンポーネント(ビル警報テーブルヘッダ)です。
     */
    static final String BILLKEIHOTABLEHEADER = "BILLKEIHOTABLEHEADER";
    //IV-V1-2-1 追加終了

    /**
     * コンポーネント(ビル警報テーブル)です。
     */
    static final String BILLKEIHOTABLE1 = "BILLKEIHOTABLE1";

    /**
     * コンポーネント(ビル警報テーブル ダブルバッファリング用)です。
     */
    static final String BILLKEIHOTABLE2 = "BILLKEIHOTABLE2";

    /**
     * コンポーネント(閉じるボタン)です。
     */
    static final String CLOSEBTN = "CLOSEBTN";

    /**
     * コンポーネント(メッセージテキストフィールド)です。
     */
    static final String MSGTXTFLD = "MSGTXTFLD";

    /**
     * ヘッダ区画の高さです。
     */
    private int headerHeight;

    /**
     * リサイズコンポネントの最低描画の高さです。
     */
    private int minimumResizeHeight;

    /**
     * 可視領域の高さです。
     */
    private int viewHeight;

    /**
     * 遠隔制御装置テーブルの高さです。
     */
    private int seigyoTalbeHeight;

    /**
     * コンポーネントのマップです。
     */
    private HashMap componentMap = new HashMap();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    GeneralEquipRemoteCtrlComponentAdapter() {

    }


    /**
     * <p>[概 要] コンポーネントを登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param component コンポーネント
     * @param componentCd コンポーネントCD
     */
    void addComponent(Component component, String componentCd) {

        componentMap.put(componentCd, new ComponentAndDefualtRectangle(component));
    }


    /**
     * <p>[概 要] コンポーネントのサイズが変わると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e コンポーネントイベント
     */
    public void componentResized(ComponentEvent e) {

        // サイズが変更されたコンテントペインの高さを取得
        int newContentPaneViewHeight = e.getComponent().getHeight();

        double mini = ((double) newContentPaneViewHeight - headerHeight);
        if (mini < minimumResizeHeight) {
            // コンテントペインの高さを最低描画高さへ戻す
            newContentPaneViewHeight = headerHeight + minimumResizeHeight;
            // 以下ウインドのサイズを戻す処理
            Component jLayeredPane = e.getComponent().getParent();
            Component jRootPane = jLayeredPane.getParent();
            Window abstractFrame = (Window) jRootPane.getParent();
            // Window の insets を取得
            Insets insets = abstractFrame.getInsets();
            // ContentPane の高さから タイトルバーの高さと枠線の幅を足しこむ
            int frameHeight = newContentPaneViewHeight + insets.top + insets.bottom;
            // Window を最低表示高さへ戻す。
            abstractFrame.setSize(abstractFrame.getWidth(), frameHeight);
        }
        // 各コンポーネントのリサイズ処理
        //IV-V1-2-1 追加行
        resizeComponent(newContentPaneViewHeight, BEFORESEIGYOTABLEHEADER);
        resizeComponent(newContentPaneViewHeight, BEFORESEIGYOTABLE1);
        resizeComponent(newContentPaneViewHeight, BEFORESEIGYOTABLE2);
        //IV-V1-2-1 追加行
        resizeComponent(newContentPaneViewHeight, AFTERSEIGYOTABLEHEADER);
        resizeComponent(newContentPaneViewHeight, AFTERSEIGYOTABLE1);
        resizeComponent(newContentPaneViewHeight, AFTERSEIGYOTABLE2);
        resizeComponent(newContentPaneViewHeight, SEIGYOSCROLLBAR);
        resizeComponent(newContentPaneViewHeight, BILLKEIHOLBL);
        //IV-V1-2-1 追加行
        resizeComponent(newContentPaneViewHeight, BILLKEIHOTABLEHEADER);
        resizeComponent(newContentPaneViewHeight, BILLKEIHOTABLE1);
        resizeComponent(newContentPaneViewHeight, BILLKEIHOTABLE2);
        resizeComponent(newContentPaneViewHeight, CLOSEBTN);
        resizeComponent(newContentPaneViewHeight, MSGTXTFLD);
    }


    /**
     * <p>[概 要] ヘッダ区画の高さを設定します。</p>
     * <p>[詳 細] ヘッダ区画のコンポネントのチェックは行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeaderHeight ヘッダ区画の高さ
     */
    void setHeaderHeight(int newHeaderHeight) {

        headerHeight = newHeaderHeight;
    }


    /**
     * <p>[概 要] リサイズコンポネント区画の最低描画の高さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinimumResizeHeight リサイズコンポネント区画の最低描画の高さ
     */
    void setMinimumResizeHeight(int newMinimumResizeHeight) {

        minimumResizeHeight = newMinimumResizeHeight;
    }


    /**
     * <p>[概 要] デフォルトコンテントペイン区画の高さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newViewHeight デフォルトコンテントペイン区画の高さ
     */
    void setViewHeight(int newViewHeight) {

        viewHeight = newViewHeight;
    }


    /**
     * <p>[概 要] コンポーネントをリサイズと再配置します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[詳 細] 特にありません。</p>
     * @param newContentPaneViewHeight コンテントペインのリサイズ後の高さ
     * @param componentCd コンポーネントCD
     */
    private void resizeComponent(int newContentPaneViewHeight, String componentCd) {

        ComponentAndDefualtRectangle temp = (ComponentAndDefualtRectangle) componentMap.get(componentCd);
        JComponent component = (JComponent) temp.getComponet();
        //Component component = temp.getComponet();
        Rectangle rectangle = temp.getDefualtRectangle();

        int newY; // Y座標
        int newHeight; // 高さ
        if (componentCd.equals(BEFORESEIGYOTABLE1)
                || componentCd.equals(BEFORESEIGYOTABLE2)
                || componentCd.equals(AFTERSEIGYOTABLE1)
                || componentCd.equals(AFTERSEIGYOTABLE2)) {
            // Y座標の設定
            newY = (int) rectangle.getY();
            // 高さの設定
            //IV-V1-2-1 修正開始
            //if (newContentPaneViewHeight <= 402) {
            if (newContentPaneViewHeight <= 423) {
                newHeight = MIN_SEIGYOTABLE;
            //} else if (newContentPaneViewHeight > 402 && newContentPaneViewHeight <= 542) {
            } else if (newContentPaneViewHeight > 423 && newContentPaneViewHeight <= 584) {
                //newHeight = ((int) (rectangle.getHeight()
                               // + (newContentPaneViewHeight - 542) + (542 - (double) viewHeight) / 2) - 21);
                newHeight = (int) (rectangle.getHeight()
                    + (newContentPaneViewHeight - 584) + (584 - (double) viewHeight) / 2);
            } else {
                //newHeight = (int) (rectangle.getHeight()
                               // + ((double) newContentPaneViewHeight - (double) viewHeight) / 2);
                newHeight = (int) (rectangle.getHeight()
                    + ((double) newContentPaneViewHeight - (double) viewHeight) / 2);
            }
            //IV-V1-2-1 修正終了

            seigyoTalbeHeight = newHeight;
            component.setBounds(component.getX(), newY, component.getWidth(), newHeight);
            component.revalidate();
            component.repaint();
        } else if (componentCd.equals(SEIGYOSCROLLBAR)) {
            // Y座標の設定
            newY = (int) rectangle.getY();
            // 高さの設定
            newHeight = seigyoTalbeHeight - SEIGYOTABLE_SEIGYOSCROLLBAR_DIFF;
            component.setBounds(component.getX(), newY, component.getWidth(), newHeight);
            component.revalidate();
            component.repaint();
        } else if (componentCd.equals(BILLKEIHOLBL)) {
            // Y座標の設定
            newY = headerHeight + seigyoTalbeHeight + SEIGYOTABLE_BILLKEIHOLBL_DIFF;
            component.setLocation((int) rectangle.getX(), newY);
        } else if (componentCd.equals(BILLKEIHOTABLE1) || componentCd.equals(BILLKEIHOTABLE2)) {
            // Y座標の設定
            //IV-V1-2-1 修正行
            //newY = headerHeight + seigyoTalbeHeight + SEIGYOTABLE_BILLKEIHOTABLE_DIFF;
            newY = headerHeight + seigyoTalbeHeight + SEIGYOTABLE_BILLKEIHOTABLE_DIFF + 21;
            // 高さの設定
            //IV-V1-2-1 修正行
            //if (newContentPaneViewHeight <= 542) {
            if (newContentPaneViewHeight <= 561) {
                newHeight = MIN_BILLKEIHOTABLE;
            } else {
                newHeight = (int) (rectangle.getHeight()
                                + ((double) newContentPaneViewHeight - (double) viewHeight) / 2);
            }
            component.setBounds(component.getX(), newY, component.getWidth(), newHeight);
            component.revalidate();
            component.repaint();
        } else if (componentCd.equals(CLOSEBTN)) {
            // Y座標の設定
            newY = newContentPaneViewHeight - CONTENTPANE_CLOSEBTN_DIFF;
            component.setLocation((int) rectangle.getX(), newY);
        } else if (componentCd.equals(MSGTXTFLD)) {
            // Y座標の設定
            newY = newContentPaneViewHeight - CONTENTPANE_MSGTXTFLD_DIFF;
            component.setLocation((int) rectangle.getX(), newY);
        //IV-V1-2-1 追加開始
        } else if (componentCd.equals(BEFORESEIGYOTABLEHEADER)
              || componentCd.equals(AFTERSEIGYOTABLEHEADER)) {
            newY = (int) rectangle.getY();
            component.setBounds(component.getX(), newY, component.getWidth(), 21);
            component.revalidate();
            component.repaint();
        } else if (componentCd.equals(BILLKEIHOTABLEHEADER)) {
            // Y座標の設定
            newY = headerHeight + seigyoTalbeHeight + SEIGYOTABLE_BILLKEIHOTABLE_DIFF;
            component.setBounds(component.getX(), newY, component.getWidth(), 21);
            component.revalidate();
            component.repaint();
            //IV-V1-2-1 追加終了
        }
    }


    /**
     * <p>[概 要] コンポネントと初期時の Rectangle を保持するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 伊藤 正顕
     */
    private class ComponentAndDefualtRectangle {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: GeneralEquipRemoteCtrlComponentAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * コンポネントです。
         */
        private Component componet;

        /**
         * Rectangle です。
         */
        private Rectangle defualtRectangle;


        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newComponet コンポネント
         */
        protected ComponentAndDefualtRectangle(Component newComponet) {

            componet = newComponet;
            defualtRectangle = componet.getBounds();
        }


        /**
         * <p>[概 要] コンポネントを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return コンポネント
         */
        Component getComponet() {

            return componet;
        }


        /**
         * <p>[概 要] Rectangle を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return Rectangle
         */
        Rectangle getDefualtRectangle() {

            return defualtRectangle;
        }
    }

}

/*
 * $Log: GeneralEquipRemoteCtrlComponentAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */