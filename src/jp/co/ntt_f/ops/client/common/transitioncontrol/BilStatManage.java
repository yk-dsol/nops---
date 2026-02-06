package jp.co.ntt_f.ops.client.common.transitioncontrol;

import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;

/**
 * <p>[概 要] ビル辺り、1画面しか開けない画面の起動状態を管理するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/19 CWK2-0048 PT2対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/19 和泉 龍 初版
 */
final class BilStatManage implements IStatManage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilStatManage.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 起動先画面をvalueに保持するMapです。
     */
    private final Map toCLMap = new HashMap();

    /**
     * ビルをvalueに保持するMapです。
     */
    private final Map bilMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BilStatManage() {
    }

    /**
     * <p>[概 要] 同一条件で、起動状態の画面があれば取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 起動元画面
     * @param data 生成判定に使用するデータ
     * @return 同一条件で、起動状態の画面があればその画面、なければnull
     * @throws TransitionException 起動状態取得に失敗した場合
     */
    public AbstractFrame get(AbstractFrame fromCL, ITransitionControlData data)
            throws TransitionException {
        String bilId = null;
        try {
            bilId = data.getBilId();
        } catch (NotSupportedException e) {
            throw new TransitionException(e);
        }
        return (AbstractFrame)toCLMap.get(bilId);
    }

    /**
     * <p>[概 要] 画面を起動状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 起動元画面
     * @param toCL 起動状態を設定する画面
     * @param data 生成判定に使用するデータ
     * @throws TransitionException 起動状態設定に失敗した場合
     */
    public void set(AbstractFrame fromCL, AbstractFrame toCL,
            ITransitionControlData data) throws TransitionException {
        String bilId = null;
        try {
            bilId = data.getBilId();
        } catch (NotSupportedException e) {
            throw new TransitionException(e);
        }
        toCLMap.put(bilId, toCL);
        bilMap.put(toCL, bilId);
    }

    /**
     * <p>[概 要] 画面の起動状態を解除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param toCL 画面
     */
    public void remove(AbstractFrame toCL) {
        Object bilId = bilMap.remove(toCL);
        toCLMap.remove(bilId);
    }
}

/*
 * $Log: BilStatManage.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */