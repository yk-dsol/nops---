package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;

// CWK2-0187 PT2 追加行
import jp.co.ntt_f.ops.message.eis.node.items.TusinSvOperationFlg;

/**
 * <p>[概 要] 警報情報（ＭＵＲＥ通信）グループを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 共通警報情報以外の個別部の setter メソッドを定義しています。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/15 CWK2-0187 PT2 対応。
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/06/15 鈴木 加奈 CWK2-0187 PT2 故障対応
 */
public final class MURECommAlarmInfoBO extends AbstractAlarmInfoGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MURECommAlarmInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理結果です。
     */
    private ProcResult procResult = ProcResult.NULL;

    /**
     * エラーコードです。
     */
    private ErrCd errCd = ErrCd.NULL;

    /**
     * センタ接続装置ＩＤです。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    // CWK2-0187 PT2 追加開始
    /**
     * 通信ＳＶ操作フラグです。
     */
    private TusinSvOperationFlg tusinSvOperationFlg = TusinSvOperationFlg.NULL;
    // CWK2-0187 PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 電文種別にＭＵＲＥ通信異常を設定します。</p>
     */
    public MURECommAlarmInfoBO() {
        super();
        super.setMsgKind(MsgKind.MURE_COMM_KIND);
    }

    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return procResult 処理結果
     */
    public ProcResult getProcResult() {
        return procResult;
    }

    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcResult 処理結果
     */
    public void setProcResult(ProcResult newProcResult) {
        this.procResult = newProcResult;
    }

    /**
     * <p>[概 要] エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return errCd エラーコード
     */
    public ErrCd getErrCd() {
        return errCd;
    }

    /**
     * <p>[概 要] エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrCd エラーコード
     */
    public void setErrCd(ErrCd newErrCd) {
        this.errCd = newErrCd;
    }

    /**
     * <p>[概 要] センタ接続装置を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return centerDivId センタ接続装置ＩＤ
     */
    public CenterDivId getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(CenterDivId newCenterDivId) {
        this.centerDivId = newCenterDivId;
    }

    // CWK2-0187 PT2 追加開始
    /**
     * <p>[概 要] 通信ＳＶ操作フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return svOperationFlg 通信ＳＶ操作フラグ
     */
    public TusinSvOperationFlg getTusinSvOperationFlg() {
        return tusinSvOperationFlg;
    }

    /**
     * <p>[概 要] 通信ＳＶ操作フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newtusinSvOperationFlg 通信ＳＶ操作フラグ
     */
    public void setTusinSvOperationFlg(TusinSvOperationFlg newtusinSvOperationFlg) {
        this.tusinSvOperationFlg = newtusinSvOperationFlg;
    }
    // CWK2-0187 PT2 追加終了

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new MURECommAlarmInfoBO();
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
                commonAlarmInfo,
                procResult,
                errCd,
                centerDivId,
                // CWK2-0187 PT2 追加行
                tusinSvOperationFlg,
        };
    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {

        commonAlarmInfo = (CommonAlarmInfoGroup) items[0];
        procResult = (ProcResult) items[1];
        errCd = (ErrCd) items[2];
        centerDivId = (CenterDivId) items[3];
        // CWK2-0187 PT2 追加行
        tusinSvOperationFlg = (TusinSvOperationFlg) items[4];

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append(super.toString());
        sb.append(", procResult = ");
        sb.append(procResult);
        sb.append(", errCd = ");
        sb.append(errCd);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        // CWK2-0187 PT2 追加開始
        sb.append(", tusinSvOperationFlg = ");
        sb.append(tusinSvOperationFlg);
        // CWK2-0187 PT2 追加終了
        sb.append("}");

        return sb.toString();

    }

}

/*
 * $Log: MURECommAlarmInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
