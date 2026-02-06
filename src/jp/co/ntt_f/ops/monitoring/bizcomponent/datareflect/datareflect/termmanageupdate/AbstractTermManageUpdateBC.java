package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractDataReflectBT;

/**
 * <p>[概 要] DBリンクを使用するビジネスコンポーネントの抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractBusinessComponent
 */
public abstract class AbstractTermManageUpdateBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractTermManageUpdateBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * DBLINK使用フラグです。
     */
    protected Boolean dblinkFlg = new Boolean(false);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected AbstractTermManageUpdateBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] DBLINK使用フラグをfalseでコンテキストに設定します。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        Boolean contextDblinkFlg = (Boolean)context.get(AbstractDataReflectBT.DBLINK_FLG);
        if (contextDblinkFlg == null || !contextDblinkFlg.booleanValue()) {
            context.put(AbstractDataReflectBT.DBLINK_FLG, dblinkFlg);
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] DBLINK使用フラグをコンテキストに設定します。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        if (dblinkFlg.booleanValue()) {
            context.put(AbstractDataReflectBT.DBLINK_FLG, dblinkFlg);
        }
    }

}

/*
 * $Log: AbstractTermManageUpdateBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */