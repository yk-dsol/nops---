package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 設備状態管理機能共通競合チェックパラメータ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class EquipStatCompeteCheckBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatCompeteCheckBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    static final String PARAM_KEY = "EQUIPSTATCOMPETECHECKBO_PARAM_KEY";

    /**
     * 正常(=0)を表す処理結果です。
     */
    static final int PROCRESULT_NORMAL = 0;

    /**
     * DI発生中(=2)を表す処理結果です。
     */
    static final int PROCRESULT_DI_UDGEN = 2;

    /**
     * 運転状態情報採取中(=8)を表す処理結果です。
     */
    static final int PROCRESULT_OPE_STAT_INFO_GET = 8;

    /**
     * 手動遠隔試験中(=3)を表す処理結果です。
     */
    static final int PROCRESULT_MANUAL_REMOTE_TEST = 3;

    /**
     * 手元試験中(=4)を表す処理結果です。
     */
    static final int PROCRESULT_HAND_TEST = 4;

    /**
     * 自動遠隔試験中(=5)を表す処理結果です。
     */
    static final int PROCRESULT_AUTO_REMOTE_TEST = 5;

    /**
     * 遠隔制御中(=6)を表す処理結果です。
     */
    static final int PROCRESULT_REMOTE_CTRL = 6;

    /**
     * RE試験中(=7)を表す処理結果です。
     */
    static final int PROCRESULT_RE_TEST = 7;

    /**
     * 運転状態情報要求を表す競合チェック用業務要求内容です。
     */
    static final String REQCONTENTS_OPESTAT_REQ = "運転状態情報要求";

    /**
     * 手動遠隔試験要求を表す競合チェック用業務要求内容です。
     */
    static final String REQCONTENTS_MANUALREMOTE_REQ = "手動遠隔試験要求";

    /**
     * 自遠隔試験要求を表す競合チェック用業務要求内容です。
     */
    static final String REQCONTENTS_AUTOREMOTE_REQ = "自動遠隔試験要求";

    /**
     * 遠隔制御要求を表す競合チェック用業務要求内容です。
     */
    static final String REQCONTENTS_REMOTECTRL_REQ = "遠隔制御要求";

    /**
     * 要求内容です。
     */
    private String reqContents;

    /**
     * 情報転送装置IDです。
     */
    private String xferId;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 排他制御有無です。
     */
    private boolean exclFlg = false;

    /**
     * 処理結果(チェック結果)です。
     */
    private int procResult = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    EquipStatCompeteCheckBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    EquipStatCompeteCheckBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 要求内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求内容
     */
    String getReqContents() {
        return reqContents;
    }

    /**
     * <p>[概 要] 要求内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReqContents 要求内容
     */
    void setReqContents(String newReqContents) {
        reqContents = newReqContents;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    void setXferId(String newXferId) {
        xferId = newXferId;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 排他制御有無(チェック結果)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 排他制御有無
     */
    boolean getExclFlg() {
        return exclFlg;
    }

    /**
     * <p>[概 要] 排他制御有無(チェック結果)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExclFlg 排他制御有無
     */
    void setExclFlg(boolean newExclFlg) {
        exclFlg = newExclFlg;
    }

    /**
     * <p>[概 要] 処理結果(チェック結果)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    int getProcResult() {
        return procResult;
    }

    /**
     * <p>[概 要] 処理結果(チェック結果)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcresult 処理結果
     */
    void setProcResult(int newProcresult) {
        procResult = newProcresult;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", reqContents = ");
        sb.append(reqContents);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", exclFlg = ");
        sb.append(exclFlg);
        sb.append(", procResult = ");
        sb.append(procResult);

        return sb.toString();

    }

}

/*
 * $Log: EquipStatCompeteCheckBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
