package jp.co.ntt_f.ops.client.base.gui.adapter;

import java.awt.Component;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.Window;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import javax.swing.JComponent;


/**
 * <p>[概 要] コンテントペインのコンポーネントイベントを受け取るためのアダプターです。</p>
 * <p>[詳 細] コンポーネントの位置及びサイズを変更時に対応しています。
 * サイズ変更機能を使用するときは下記の構成に従ってコンポネントを登録してください。
 * <pre>
 * ┏━━━━━━ frame  ━━━━┳┳┳┓
 * ┣━━━━  content pane  ━━┻┻┻┫←┐←───────────┐
 * ┃   header component 2             ┃  │                        │
 * ┃       header component 1         ┃ ヘッダ区画の高さ           │
 * ┃  header component 3              ┃  │                        │
 * ┣━━━━━━━━━━━━━━━━━┫←┘                        │
 * ┃     resize component 1           ┃                            │
 * ┃                                  ┃                            │
 * ┃          resize component 3      ┃ resize area(リサイズ区画)  │
 * ┃                                  ┃                     デフォルトのコンテントペイン区画の高さ
 * ┃     resize component 2           ┃                            │
 * ┃                                  ┃                            │
 * ┃                                  ┃                            │
 * ┣━━━━━━━━━━━━━━━━━┫←┐                        │
 * ┃    fotter component 1            ┃ フッタ区画の高さ           │
 * ┃           footer component 2     ┃  │                        │
 * ┗━━━━━━━━━━━━━━━━━┛←┘←───────────┘
 * </pre>
 * <font color="red">各コンポネントの <code>setLocation(int, int)</code>
 * header ,resize component, footer への <code>setPreferredSize(int, int)</code>
 * は必ず行う必要があります。
 * </font>
 * <p>
 * resize component, footer component の複数登録は可能です。
 * 水平方向の変更は行いません。
 * リサイズ区画のコンポネントはデフォルトのコンテントペインの区画、
 * リサイズされたコンテントペインの区画、
 * ヘッダ区画、フッタ区画の幅を考慮した残りの高さで
 * 高さ(size)と位置(location)が設定されます。
 * <p>
 * フッタ区画のコンポネントはデフォルトのコンテントペインの区画、
 * リサイズされたコンテントペインの区画、
 * ヘッダ区画、フッタ区画の幅を考慮した残りの高さで
 * 位置(location)が設定されます。
 * </pre>
 * <p/>
 * 例 デフォルト
 * <pre>
 * ┏━━━━━━ frame  ━━━━┳┳┳┓
 * ┣━━━━  content pane  ━━┻┻┻┫←┐←───────────┐
 * ┃   header component 2             ┃  │                        │
 * ┃       header component 1         ┃ ヘッダ区画の高さ           │
 * ┃  header component 3              ┃  │                        │
 * ┣━━━━━━━━━━━━━━━━━┫←┘                        │
 * ┃     resize component 1           ┃                            │
 * ┃                                  ┃                            │
 * ┃          resize component 3      ┃ resize area(リサイズ区画)  │
 * ┃                                  ┃                     デフォルトのコンテントペイン区画の高さ
 * ┃     resize component 2           ┃                            │
 * ┃                                  ┃                            │
 * ┃                                  ┃                            │
 * ┣━━━━━━━━━━━━━━━━━┫←┐                        │
 * ┃    fotter component 1            ┃ フッタ区画の高さ           │
 * ┃           footer component 2     ┃  │                        │
 * ┗━━━━━━━━━━━━━━━━━┛←┘←───────────┘
 * </pre>
 * resize により 画面幅拡張時
 * <pre>
 * ┏━━━━━━ frame  ━━━━┳┳┳┓
 * ┣━━━━  content pane  ━━┻┻┻┫←┐←───────────┐
 * ┃   header component 2             ┃  │                        │
 * ┃       header component 1         ┃ ヘッダ区画の高さ           │
 * ┃  header component 3              ┃  │                        │
 * ┣━━━━━━━━━━━━━━━━━┫←┘                        │
 * ┃     resize component 1           ┃                            │
 * ┃                                  ┃                            │
 * ┃                                  ┃                            │
 * ┃          resize component 3      ┃ resize area(リサイズ区画)  │
 * ┃                                  ┃                     リサイズされたコンテントペイン区画の高さ
 * ┃                                  ┃                            │
 * ┃     resize component 2           ┃                            │
 * ┃                                  ┃                            │
 * ┃                                  ┃                            │
 * ┃                                  ┃                            │
 * ┃                                  ┃                            │
 * ┣━━━━━━━━━━━━━━━━━┫←┐                        │
 * ┃    fotter component 1            ┃ フッタ区画の高さ           │
 * ┃           footer component 2     ┃  │                        │
 * ┗━━━━━━━━━━━━━━━━━┛←┘←───────────┘
 * </pre>
 * resize により 画面幅縮小時
 * <pre>
 * ┏━━━━━━ frame  ━━━━┳┳┳┓
 * ┣━━━━  content pane  ━━┻┻┻┫←┐←───────────┐
 * ┃   header component 2             ┃  │                        │
 * ┃       header component 1         ┃ ヘッダ区画の高さ           │
 * ┃  header component 3              ┃  │                        │
 * ┣━━━━━━━━━━━━━━━━━┫←┘                        │
 * ┃     resize component 1           ┃                     リサイズされたコンテントペイン区画の高さ
 * ┃          resize component 3      ┃ resize area(リサイズ区画)  │
 * ┃     resize component 2           ┃                            │
 * ┃                                  ┃                            │
 * ┣━━━━━━━━━━━━━━━━━┫←┐                        │
 * ┃    fotter component 1            ┃ フッタ区画の高さ           │
 * ┃           footer component 2     ┃  │                        │
 * ┗━━━━━━━━━━━━━━━━━┛←┘←───────────┘
 * </pre>
 *
 * resize により 画面幅縮小時
 * resize component の領域が確保できないときで resize コンポネントの最低描画の高さ
 * が設定されていないとき
 * <pre>
 * ┏━━━━━━ frame  ━━━━┳┳┳┓
 * ┣━━━━  content pane  ━━┻┻┻┫←┐←───────────┐
 * ┃   header component 2             ┃  │                        │
 * ┃       header component 1         ┃ ヘッダ区画の高さ           │
 * ┃  header component 3              ┃  │                 リサイズされたコンテントペイン区画の高さ
 * ┣━━━━━━━━━━━━━━━━━┫←┤                        │
 * ┃    fotter component 1            ┃ フッタ区画の高さ           │
 * ┃           footer component 2     ┃  │                        │
 * ┗━━━━━━━━━━━━━━━━━┛←┘←───────────┘
 * </pre>
 * 上記図より画面を縮小することはできなくします。<br />
 * （ヘッダ区画、フッタ区画の表示は保障されます。）
 * <p />
 * resize により 画面幅縮小時
 * resize component の領域が確保できないときで resize コンポネントの最低描画の高さ
 * が設定されているとき
 * <pre>
 * ┏━━━━━━ frame  ━━━━┳┳┳┓
 * ┣━━━━  content pane  ━━┻┻┻┫←┐←───────────┐
 * ┃   header component 2             ┃  │                        │
 * ┃       header component 1         ┃ ヘッダ区画の高さ           │
 * ┃  header component 3              ┃  │                 リサイズされたコンテントペイン区画の高さ
 * ┣━━━━━━━━━━━━━━━━━┫←┘←┐                    │
 * ┃     resize component 1           ┃      │                    │
 * ┃          resize component 3      ┃ 最低リサイズ区画の高さ     │
 * ┃     resize component 2           ┃      │                    │
 * ┃                                  ┃      │                    │
 * ┣━━━━━━━━━━━━━━━━━┫←┐←┘                    │
 * ┃    fotter component 1            ┃ フッタ区画の高さ           │
 * ┃           footer component 2     ┃  │                        │
 * ┗━━━━━━━━━━━━━━━━━┛←┘←───────────┘
 * </pre>
 * 上記図より画面を縮小することはできなくします。<br />
 * （ヘッダ区画、最低リサイズ区画、フッタ区画の表示は保障されます。）
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public class ContentPaneComponentAdapter extends ComponentAdapter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ContentPaneComponentAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * フッタ区画の高さです。
     */
    private int footerHeight;

    /**
     * ヘッダ区画の高さです。
     */
    private int headerHeight;

    /**
     * resize コンポネントの最低描画の高さです。
     */
    private int minimumResizeHeight = 0;

    /**
     * 再配置するコンポーネントのリストです。
     */
    private ArrayList relocationComponents = new ArrayList();

    /**
     * リサイズするコンポーネントのリストです。
     */
    private ArrayList resizeComponents = new ArrayList();

    /**
     * 可視領域の高さです。
     */
    private int viewHeight;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws IllegalArgumentException newFrame が null の場合
     */
    public ContentPaneComponentAdapter() {

    }


    /**
     * <p>[概 要] 再配置するコンポーネント(フッタ区画のコンポネント)を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRelocationComponent 再配置するコンポーネント
     * @throws IllegalArgumentException 再配置するコンポーネントがフッタ区画と整合が取れない場合
     */
    public void addRelocationComponent(Component newRelocationComponent) {

        relocationComponents.add(new ComponentAndDefualtRectangle(
                        newRelocationComponent));
        this.checkRelocationComponents();
    }


    /**
     * <p>[概 要] リサイズと再配置するコンポーネント(リサイズ区画のコンポネント)を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResizeComponent リサイズするコンポーネント
     * @throws IllegalArgumentException リサイズするコンポーネントがリサイズ区画と整合が取れない場合
     */
    public void addResizeComponent(Component newResizeComponent) {

        resizeComponents.add(new ComponentAndDefualtRectangle(
                        newResizeComponent));
        this.checkResizeComponents();
    }


    /**
     * <p>[概 要] コンポーネントのサイズが変わると呼び出されます。</p>
     * <p>[詳 細] コンポーネントのサイズの変更に伴い、以下の制御を行います。
     *            １．フレームの幅をリサイズ幅に設定。
     *            ２．リサイズを行うコンポーネントをフレームのリサイズ幅にあわせてリサイズ。（及び再配置）
     *            ３．再配置を行うコンポーネントをフレームのリサイズ幅にあわせて再配置。
     * <p>[備 考] 特にありません。</p>
     * <p>[詳 細] 特にありません。</p>
     * @param e コンポーネントイベント
     */
    public void componentResized(ComponentEvent e) {

        // サイズが変更されたコンテントペインの高さを取得
        int newContentPaneViewHeight = e.getComponent().getHeight();

        double mini = ((double) newContentPaneViewHeight
                        - (double) footerHeight - headerHeight);

        if (mini < minimumResizeHeight) {

            // コンテントペインの高さを最低描画高さへ戻す
            newContentPaneViewHeight = footerHeight + headerHeight
                            + minimumResizeHeight;
        }
        resizeComponent(newContentPaneViewHeight);

        relocationComponent(newContentPaneViewHeight);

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


    /**
     * <p>[概 要] フッタ区画の高さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFooterHeight フッタ区画の高さ
     * @throws IllegalArgumentException フッタ区画の高さが登録されたコンポネントと整合が取れない場合
     */
    public void setFooterHeight(int newFooterHeight) {

        if (newFooterHeight < 0) {

            throw new IllegalArgumentException("newFooterHeight is negative. "
                            + newFooterHeight);
        }

        footerHeight = newFooterHeight;
        this.checkRelocationComponents();
        this.checkResizeComponents();
    }


    /**
     * <p>[概 要] ヘッダ区画の高さを設定します。</p>
     * <p>[詳 細] ヘッダ区画のコンポネントのチェックは行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeaderHeight ヘッダ区画の高さ
     * @throws IllegalArgumentException ヘッダ区画の高さが登録されたコンポネントと整合が取れない場合
     */
    public void setHeaderHeight(int newHeaderHeight) {

        if (newHeaderHeight < 0) {

            throw new IllegalArgumentException("newHeaderHeight is negative. "
                            + newHeaderHeight);
        }
        headerHeight = newHeaderHeight;
        this.checkRelocationComponents();
        this.checkResizeComponents();
    }


    /**
     * <p>[概 要] リサイズコンポネント区画の最低描画の高さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMinimumResizeHeight リサイズコンポネント区画の最低描画の高さ
     * @throws IllegalArgumentException リサイズコンポネント区画の最低描画の高さが負数の場合
     */
    public void setMinimumResizeHeight(int newMinimumResizeHeight) {

        if (newMinimumResizeHeight < 0) {

            throw new IllegalArgumentException(
                            "newMinimumResizeHeight is negative. "
                                            + newMinimumResizeHeight);
        }
        minimumResizeHeight = newMinimumResizeHeight;
    }


    /**
     * <p>[概 要] デフォルトコンテントペイン区画の高さを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newViewHeight デフォルトコンテントペイン区画の高さ
     * @throws IllegalArgumentException デフォルトコンテントペイン区画の高さが登録されたコンポネントと整合が取れない場合
     */
    public void setViewHeight(int newViewHeight) {

        if (newViewHeight < 0) {

            throw new IllegalArgumentException("newViewHeight is negative. "
                            + newViewHeight);
        }
        viewHeight = newViewHeight;
        this.checkRelocationComponents();
        this.checkResizeComponents();
    }


    /**
     * <p>[概 要] コンポーネントをリサイズと再配置します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[詳 細] 特にありません。</p>
     * @param newContentPaneViewHeight コンテントペインのリサイズ後の高さ
     */
    private void resizeComponent(int newContentPaneViewHeight) {

        // 変更後のリサイズ領域の割合
        double resizePar = ((double) newContentPaneViewHeight
                        - (double) footerHeight - headerHeight)
                        / ((double) viewHeight - (double) footerHeight - headerHeight);
        // リサイズコンポーネントの個数
        int cntComp = resizeComponents.size();

        for (int i = 0; i < cntComp; i++) {

            ComponentAndDefualtRectangle temp = (ComponentAndDefualtRectangle) resizeComponents
                            .get(i);

            JComponent component = (JComponent)temp.getComponet();

            if (resizePar <= 0) {

                component.setSize(component.getWidth(), 0);
                component.revalidate();
                component.repaint();
            } else {

                Rectangle rectangle = temp.getDefualtRectangle();

                int newY = (int) (((rectangle.getY() - headerHeight) * resizePar) + headerHeight);

                int newHeight = (int) (rectangle.getHeight() * resizePar);

                component.setBounds(component.getX(), newY, component
                                .getWidth(), newHeight);
                component.revalidate();
                component.repaint();
            }
        }
    }


    /**
     * <p>[概 要] フッタコンポーネントを再配置します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[詳 細] 特にありません。</p>
     * @param newContentPaneViewHeight コンテントペインのリサイズ後の高さ
     */
    private void relocationComponent(int newContentPaneViewHeight) {

        // 再配置コンポーネントの個数
        int cntComp2 = relocationComponents.size();

        for (int i = 0; i < cntComp2; i++) {
            // コンポネントを再配置する。
            ComponentAndDefualtRectangle temp = (ComponentAndDefualtRectangle) relocationComponents
                            .get(i);
            Component component2 = temp.getComponet();

            Rectangle rectangle = temp.getDefualtRectangle();

            int newY = (int) ((rectangle.getY() - (viewHeight - footerHeight))
                            + (newContentPaneViewHeight - footerHeight));
            component2.setLocation((int) rectangle.getX(), newY);
        }
    }


    /**
     * <p>[概 要] 再配置コンポネント（フッタコンポネント）がフッタ区画高さの範囲内で設定されているかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws IllegalArgumentException 再配置コンポネント（フッタコンポネント）がフッタ区画高さの範囲内で設定されている場合
     */
    private void checkRelocationComponents() {

        int size = relocationComponents.size();

        for (int i = 0; i < size; i++) {
            ComponentAndDefualtRectangle tmp = (ComponentAndDefualtRectangle) relocationComponents
                            .get(i);
            double y = tmp.getDefualtRectangle().getY();
            if (y < (viewHeight - footerHeight) || viewHeight < y) {
                throw new IllegalArgumentException(
                                "relocation component outside of footer area. "
                                                + tmp.getComponet()
                                                + " DefualtRectangle:"
                                                + tmp.getDefualtRectangle());
            }
        }

    }


    /**
     * <p>[概 要] リサイズコンポネントがリサイズ区画高さの範囲内で設定されているかチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws IllegalArgumentException リサイズコンポネントがリサイズ区画の外で設定されている場合
     */
    private void checkResizeComponents() {

        int size = resizeComponents.size();
        for (int i = 0; i < size; i++) {
            ComponentAndDefualtRectangle tmp = (ComponentAndDefualtRectangle) resizeComponents
                            .get(i);
            double y = tmp.getDefualtRectangle().getY();
            if (y < headerHeight || (viewHeight - footerHeight) < y) {
                throw new IllegalArgumentException(
                                "resize component outside of resize area. "
                                                + tmp.getComponet()
                                                + " DefualtRectangle:"
                                                + tmp.getDefualtRectangle());
            }
        }
    }


    /**
     * <p>[概 要] コンポネントと初期時の Rectangle を保持するクラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 福井 紀隆
     */
    private class ComponentAndDefualtRectangle {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: ContentPaneComponentAdapter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
        public Component getComponet() {

            return componet;
        }


        /**
         * <p>[概 要] Rectangle を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return Rectangle
         */
        public Rectangle getDefualtRectangle() {

            return defualtRectangle;
        }
    }

}


/*
 * $Log: ContentPaneComponentAdapter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */