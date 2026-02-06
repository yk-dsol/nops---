package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 設備状態管理要求電文抽象化クラスです。</p>
 * <p>[詳 細] 要求電文振分に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/11 CWK2-0011 SP 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/4/11 野崎 啓史 CWK2-0011 SP 機能改善
 */
public abstract class AbstractEquipStatManageBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractEquipStatManageBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "ABSTRACTEQUIPSTATMANAGEBO_PARAM_KEY";

    /**
     * 登録(=1)を表す処理種別CDです。
     */
    public static final int PROCSBT_ENTRY = 1;

    /**
     * 削除(=2)を表す処理種別CDです。
     */
    public static final int PROCSBT_DELETE = 2;

    /**
     * 状態取得(=3)を表す処理種別CDです。
     */
    public static final int PROCSBT_STATGET = 3;

    /**
     * 要求種別CDです。
     */
    private int youkyuSbt = NullValueConstants.INT_NULL;

    /**
     * 処理種別CDです。
     */
    private int procSbt = NullValueConstants.INT_NULL;

    // CWK2-0011 SP 追加開始
    /**
     * 上限値チェック要否フラグです。
     */
    private boolean limitCheckFlg = true;
    // CWK2-0011 SP 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractEquipStatManageBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public AbstractEquipStatManageBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 要求種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求種別CD
     */
    public int getYoukyuSbt() {
        return youkyuSbt;
    }

    /**
     * <p>[概 要] 要求種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyuSbt 要求種別CD
     */
    public void setYoukyuSbt(int newYoukyuSbt) {
        this.youkyuSbt = newYoukyuSbt;
    }

    /**
     * <p>[概 要] 処理種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理種別CD
     */
    public int getProcSbt() {
        return procSbt;
    }

    /**
     * <p>[概 要] 処理種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcSbt 処理種別CD
     */
    public void setProcSbt(int newProcSbt) {
        this.procSbt = newProcSbt;
    }

    /**
     * <p>[概 要] 上限値チェック要否フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0011SP対応により追加。</p>
     * @return 上限値チェック要否フラグ
     */
    public boolean isLimitCheckFlg() {
        return limitCheckFlg;
    }

    /**
     * <p>[概 要] 上限値チェック要否フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0011SP対応により追加。</p>
     * @param newLimitCheckFlg 上限値チェック要否フラグ
     */
    public void setLimitCheckFlg(boolean newLimitCheckFlg) {
        limitCheckFlg = newLimitCheckFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", youkyuSbt = ");
        sb.append(youkyuSbt);
        sb.append(", procSbt = ");
        sb.append(procSbt);
        // CWK2-0011 SP 追加開始
        sb.append(", limitCheckFlg = ");
        sb.append(limitCheckFlg);
        // CWK2-0011 SP 追加終了

        return sb.toString();
    }

}

/*
 * $Log: AbstractEquipStatManageBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */