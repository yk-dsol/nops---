package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 各業務へデータ作成完了通知を行うビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */
public final class GetDataNoticeBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(GetDataNoticeBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "各業務へデータ作成完了通知機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetDataNoticeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        GetDataReflectMdbMessageBO req = (GetDataReflectMdbMessageBO)
                        context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        try {

            // 特定作業フラグ、業拡装置有無フラグ、設備運転状態のテーブルが変更された場合 監視業務へ
            if (req.isKansiNoticeFlg()) {

                DataCreateNoticeBO noticeBo = createKansiNoticeInfo(req);
                if (noticeBo.getDetailBO() != null) {
                    if (MHH.isDebug()) {
                        MHH.debug("◇監視依頼要求通知情報◇" + noticeBo.toString());

                        DataCreateNoticeDetailBO[] detailBo = noticeBo.getDetailBO();
                        for (int i = 0; i < detailBo.length; i++) {
                            MHH.debug("◇監視依頼要求通知情報(詳細)◇" + detailBo.toString());
                        }
                    }
                    // 監視業務 通知機能へ通知する
                    // ↓以下業務へ通知する機能を呼び出すSRCを追加して下さい。
                    // ※注：DataCreateNoticeBOを引数にとして、業務へ通知する機能を呼び出して下さい。

                    // ↑以上は業務へ通知する機能を呼び出すSRCを追加して下さい。

                }
            }

            // 装置・供給先対応が変更された場合
            if (req.isOutaiNoticeflg()) {
                DataCreateNoticeBO noticeBo = createOutaiNoticeInfo(req);

                if (noticeBo.getDetailBO() != null) {
                    if (MHH.isDebug()) {
                        MHH.debug("◇監視依頼要求通知情報◇" + noticeBo.toString());

                        DataCreateNoticeDetailBO[] detailBo = noticeBo.getDetailBO();
                        for (int i = 0; i < detailBo.length; i++) {
                            MHH.debug("◇監視依頼要求通知情報(詳細)◇" + detailBo.toString());
                        }
                    }
                    // 対応業務 通知機能へ通知する
                    // ↓以下業務へ通知する機能を呼び出すSRCを追加して下さい。
                    // ※注：DataCreateNoticeBOを引数にとして、業務へ通知する機能を呼び出して下さい。

                    // ↑以上は業務へ通知する機能を呼び出すSRCを追加して下さい。
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (Exception e) {
            EquipLogUtil.writeSystemWarningLog(FUNCTION_NAME, req.getUserId(), e);
        }
    }

    /**
     * <p>[概 要] データ作成開始通知内容処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mdbBo 非同期処理データ変更要求電文
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @return noticeBo NoticeBOを返す
     */
    public DataCreateNoticeBO createKansiNoticeInfo(GetDataReflectMdbMessageBO mdbBo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        DataCreateNoticeBO noticeBo = new DataCreateNoticeBO();
        noticeBo.setOpssbtCd(mdbBo.getOpcSbtCd());    // 東西OPC識別CD
        noticeBo.setBegEndSikibetu("2");              // 開始・終了識別

        ArrayList statusList = mdbBo.getKansiNoticelist();

        if (statusList.size() > 0) {
            DataCreateNoticeDetailBO[] detailBo = new DataCreateNoticeDetailBO[statusList.size()];

            for (int i = 0; i < statusList.size(); i++) {
                detailBo[i] = new DataCreateNoticeDetailBO();
                detailBo[i] = (DataCreateNoticeDetailBO)statusList.get(i);
            }
            noticeBo.setRepeatCount(String.valueOf(statusList.size()));
            noticeBo.setDetailBO(detailBo);
        }
        return noticeBo;
    }

    /**
     * <p>[概 要] データ作成開始通知内容処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mdbBo 非同期処理データ変更要求電文
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @return noticeBo NoticeBOを返す
     */
    public DataCreateNoticeBO createOutaiNoticeInfo(GetDataReflectMdbMessageBO mdbBo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        DataCreateNoticeBO noticeBo = new DataCreateNoticeBO();
        noticeBo.setOpssbtCd(mdbBo.getOpcSbtCd());    // 東西OPC識別CD
        noticeBo.setBegEndSikibetu("2");              // 開始・終了識別

        ArrayList statusList = mdbBo.getOutaiNoticelist();

        if (statusList.size() > 0) {
            DataCreateNoticeDetailBO[] detailBo = new DataCreateNoticeDetailBO[statusList.size()];

            for (int i = 0; i < statusList.size(); i++) {
                detailBo[i] = new DataCreateNoticeDetailBO();
                detailBo[i] = (DataCreateNoticeDetailBO)statusList.get(i);
            }
            noticeBo.setRepeatCount(String.valueOf(statusList.size()));
            noticeBo.setDetailBO(detailBo);
        }
        return noticeBo;
    }


    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: GetDataNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
