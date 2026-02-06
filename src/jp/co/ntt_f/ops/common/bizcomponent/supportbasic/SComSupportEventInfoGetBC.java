package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//CWK2-0030MA 追加行
import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0030MA 削除行
//import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 操作履歴登録用の対応機能共通ビジネスコンポーネントです。</p>
 * <p>[詳 細] SQL実行用中小クラスを使用したデータベースアクセスクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/17 CWK2-0030MA 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/01 内海 淳 初版
 * @author 2006/08/17 藤本 勇人 CWK2-0030MA 対応
 */
//CWK2-0030MA 修正開始
//public class SComSupportEventInfoGetBC extends AbstractOperationBusinessComponent {
public class SComSupportEventInfoGetBC extends AbstractBusinessComponent {
//CWK2-0030MA 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportEventInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "操作履歴登録用の対応機能共通ビジネスコンポーネント";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportEventInfoGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SComSupportEventInfoGetBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // コネクションの取得をします。
        DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

        // リクエストBOを宣言します。
        SComSupportEventInfoBO reqBo =
                (SComSupportEventInfoBO)componentContext.get(SComSupportEventInfoBO.REQUEST_MESSAGE_KEY);

        // レスポンスBOを宣言します。
        SComSupportEventInfoBO resBo = new SComSupportEventInfoBO(reqBo);

        List lst = null;
        Map map = null;

        if (MHH.isDebug()) {
            MHH.debug("#### 操作履歴登録用の対応機能 開始");
            MHH.debug("reqBo :" + reqBo.toString());
        }

        try {

            if (reqBo == null) {
                // ＢＯがnull値の場合。
                if (MHH.isDebug()) {
                    MHH.debug("## ＢＯが未設定の為、処理を終了します。");
                }

                return; // 処理終了
            }
            if (reqBo.getTaiouId() == NullValueConstants.LONG_NULL
                    && reqBo.getTaiouRid() == NullValueConstants.LONG_NULL) {
                // 対応ＩＤが正しく設定されていない場合。
                if (MHH.isDebug()) {
                    MHH.debug("## 対応基本ＩＤが未設定の為、処理を終了します。");
                }

                return; // 処理終了
            }

            if (MHH.isDebug()) {
                if (reqBo.getTaiouId() == NullValueConstants.LONG_NULL) {
                    MHH.debug("## 対応履歴情報検索");
                } else {
                    MHH.debug("## 対応基本情報検索");
                }
            }

            SComSupportEventInfoGetDAO infoDao = new SComSupportEventInfoGetDAO();
            lst = (ArrayList)infoDao.select(conn, reqBo);

            if (lst.size() == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("## 対応基本情報が存在しない為、処理を終了します。");
                }

                return; // 処理終了
            } else {
                map = (HashMap)lst.get(0);
                if (map.get(SComSupportEventInfoBO.TAIOU_ID_KEY) != null) {
                    resBo.setTaiouId(Long.parseLong(
                            map.get(SComSupportEventInfoBO.TAIOU_ID_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.TAIOU_NO_KEY) != null) {
                    resBo.setTaiouNo(
                            map.get(SComSupportEventInfoBO.TAIOU_NO_KEY).toString());
                }
                if (map.get(SComSupportEventInfoBO.SITEN_CD_KEY) != null) {
                    resBo.setSitenCd(Integer.parseInt(
                            map.get(SComSupportEventInfoBO.SITEN_CD_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.SITEN_RID_KEY) != null) {
                    resBo.setSitenRid(Long.parseLong(
                            map.get(SComSupportEventInfoBO.SITEN_RID_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.EIGYO_CD_KEY) != null) {
                    resBo.setEigyoCd(Integer.parseInt(
                            map.get(SComSupportEventInfoBO.EIGYO_CD_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.EIGYO_RID_KEY) != null) {
                    resBo.setEigyoRid(Long.parseLong(
                            map.get(SComSupportEventInfoBO.EIGYO_RID_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.SC_CD_KEY) != null) {
                    resBo.setScCd(Integer.parseInt(
                            map.get(SComSupportEventInfoBO.SC_CD_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.SC_RID_KEY) != null) {
                    resBo.setScRid(Long.parseLong(
                            map.get(SComSupportEventInfoBO.SC_RID_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.BILL_ID_KEY) != null) {
                    resBo.setBillId(
                            map.get(SComSupportEventInfoBO.BILL_ID_KEY).toString());
                }
                if (map.get(SComSupportEventInfoBO.BILL_RID_KEY) != null) {
                    resBo.setBillRid(Long.parseLong(
                            map.get(SComSupportEventInfoBO.BILL_RID_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.BILL_TA_NM_KEY) != null) {
                    resBo.setBillTaNm(
                            map.get(SComSupportEventInfoBO.BILL_TA_NM_KEY).toString());
                }
                if (map.get(SComSupportEventInfoBO.FLOOR_CD_KEY) != null) {
                    resBo.setFloorCd(Integer.parseInt(
                            map.get(SComSupportEventInfoBO.FLOOR_CD_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.FLOOR_TA_NM_KEY) != null) {
                    resBo.setFloorTaNm(
                            map.get(SComSupportEventInfoBO.FLOOR_TA_NM_KEY).toString());
                }
                if (map.get(SComSupportEventInfoBO.SOTI_ID_KEY) != null) {
                    resBo.setSotiId(
                            map.get(SComSupportEventInfoBO.SOTI_ID_KEY).toString());
                }
                if (map.get(SComSupportEventInfoBO.KSOUCHI_RID_KEY) != null) {
                    resBo.setKsouchiRid(Long.parseLong(
                            map.get(SComSupportEventInfoBO.KSOUCHI_RID_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.TAIOU_SOT_NM_KEY) != null) {
                    resBo.setTaiouSotNm(
                            map.get(SComSupportEventInfoBO.TAIOU_SOT_NM_KEY).toString());
                }
                if (map.get(SComSupportEventInfoBO.SISNKAI_BK_CD_KEY) != null) {
                    resBo.setSisnkaiBkCd(Integer.parseInt(
                            map.get(SComSupportEventInfoBO.SISNKAI_BK_CD_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.SISNKAI_BK_RID_KEY) != null) {
                    resBo.setSisnkaiBkRid(Long.parseLong(
                            map.get(SComSupportEventInfoBO.SISNKAI_BK_RID_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.SISNKAI_SOTA_CD_KEY) != null) {
                    resBo.setSisnkaiSotaCd(Integer.parseInt(
                            map.get(SComSupportEventInfoBO.SISNKAI_SOTA_CD_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.SISNKAI_SO_RID_KEY) != null) {
                    resBo.setSisnkaiSoRid(Long.parseLong(
                            map.get(SComSupportEventInfoBO.SISNKAI_SO_RID_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.SISNKAI_NM_KEY) != null) {
                    resBo.setSisnkaiTaNm(
                            map.get(SComSupportEventInfoBO.SISNKAI_NM_KEY).toString());
                }
                if (map.get(SComSupportEventInfoBO.SISNJGSH_CD_KEY) != null) {
                    resBo.setSisnjgshCd(Integer.parseInt(
                            map.get(SComSupportEventInfoBO.SISNJGSH_CD_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.SISNJGSH_RID_KEY) != null) {
                    resBo.setSisnjgshRid(Long.parseLong(
                            map.get(SComSupportEventInfoBO.SISNJGSH_RID_KEY).toString()));
                }
                if (map.get(SComSupportEventInfoBO.KEIHOU_TA_NM_KEY) != null) {
                    resBo.setKeihouNm(
                            map.get(SComSupportEventInfoBO.KEIHOU_TA_NM_KEY).toString());
                }
                if (map.get(SComSupportEventInfoBO.KEIHOUSBT_NM_KEY) != null) {
                    resBo.setKeihousbtNm(
                            map.get(SComSupportEventInfoBO.KEIHOUSBT_NM_KEY).toString());
                }
                if (map.get(SComSupportEventInfoBO.TAIOUBUNRUI_NM_KEY) != null) {
                    resBo.setTaioubunruiNm(
                            map.get(SComSupportEventInfoBO.TAIOUBUNRUI_NM_KEY).toString());
                }
            }

        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("## SQLExceptionの為、処理を終了します。");
                MHH.debug("##【ErrorCode:" + e.getErrorCode() +  "】");
                MHH.debug("##【Message:" + e.getMessage() +  "】");
            }

            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            componentContext.put(SComSupportEventInfoBO.RESPONSE_MESSAGE_KEY, resBo);
            if (MHH.isDebug()) {
                MHH.debug("resBo :" + resBo.toString());
                MHH.debug("#### 操作履歴登録用の対応機能 終了");
            }
        }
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
 * $Log: SComSupportEventInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
