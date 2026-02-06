package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.gensttnlist.opestatinfo;

import java.sql.SQLException;
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.opestatinfo.OpeStatSelectReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.gensttn.opestatinfo.OpeStatSelectRsltMsgBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備運転項目数検索コンポーネントです。</p>
 * <p>[詳 細] 設備運転項目数検索を担うクラスです。各DAOクラスを呼び出し、検索結果を返します。</p>
 * <p>[備 考] 設備運転項目数検索トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class OpeStatInfoSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoSrchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転項目数検索処理ビジネスコンポーネント";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(OpeStatInfoSrchBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeStatInfoSrchBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // 要求電文の取得
            OpeStatSelectReqMsgBO req = (OpeStatSelectReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            OpeStatSelectRsltMsgBO rslt = new OpeStatSelectRsltMsgBO(req);

            if (MHH.isDebug()) {
                MHH.debug("試験項目情報取得:FunctionCallId = " + req.getFunctionCallId());
            }
            if (OpeStatSelectReqMsgBO.OPESTATINFO_CALL.equals(req.getFunctionCallId())) {
                selectUntenInfo(context,
                        req,
                        rslt
                        );
            } else {
                selectCheckInfo(context,
                        req,
                        rslt
                        );
            }

            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
            if (MHH.isDebug()) {
                MHH.debug("試験項目情報取得処理:結果電文をコンポーネントコンテキストに格納");
            }

        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (MHH.isDebug()) {
                MHH.debug("BusinessComponentException IN:doMain Error: " + e.toString());
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (MHH.isDebug()) {
                MHH.debug("EscapeBusinessComponentException IN:doMain Error: " + e.toString());
            }
            throw e;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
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

    /**
     * <p>[概 要] 運転状態情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void selectUntenInfo(
            BusinessComponentContext context,
            OpeStatSelectReqMsgBO req,
            OpeStatSelectRsltMsgBO rslt)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException
    {
            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得処理 start");
                MHH.debug("親装置として試験項目情報取得処理 開始");
            }
            // 親装置として試験項目情報取得処理
            List lstParentInfo = (List)selectSotiInfo(context,
                        req,
                        rslt);
            int iParentInfoCnt = ((Integer) lstParentInfo.get(0)).intValue();
            if (MHH.isDebug()) {
                MHH.debug("親装置として試験項目情報取得処理 終了:iParentInfoCnt = " + iParentInfoCnt);
            }
            if (iParentInfoCnt < 1) {
                if (MHH.isDebug()) {
                    MHH.debug("子装置として試験項目情報取得処理 開始");
                }
                // 子装置として試験項目情報取得処理
                List lstChildInfo = (List)selectSotiHierarchyInfo(context,
                            req,
                            rslt);
                int lstChildInfoCnt = ((Integer) lstChildInfo.get(0)).intValue();
                if (MHH.isDebug()) {
                    MHH.debug("子装置として試験項目情報取得処理 終了:lstChildInfoCnt = " + lstChildInfoCnt);
                }
                if (lstChildInfoCnt < 1) {
                    // 親装置、子装置ともに0件であった
                    rslt.setInfoRsltCnt(0);
                    rslt.setSknKomokuNm("");
                    rslt.setShoriNo("");
                    rslt.setParentSotiId("");
                    rslt.setChildSotiId("");
                } else if (lstChildInfoCnt == 1) {
                    // 子装置で1件であった
                    rslt.setInfoRsltCnt(((Integer)lstChildInfo.get(0)).intValue());
                    rslt.setSknKomokuNm((String)lstChildInfo.get(1));
                    rslt.setShoriNo((String)lstChildInfo.get(2));
                    rslt.setParentSotiId((String)lstChildInfo.get(3));
                    rslt.setChildSotiId((String)lstChildInfo.get(4));
                } else {
                    // 子装置で親が2件以上であった
                    rslt.setInfoRsltCnt(((Integer)lstChildInfo.get(0)).intValue());
                    rslt.setSknKomokuNm("");
                    rslt.setShoriNo("");
                    rslt.setParentSotiId((String)lstChildInfo.get(3));
                    rslt.setChildSotiId("");
                }
            } else if (iParentInfoCnt == 1) {
                // 親装置であった
                rslt.setInfoRsltCnt(((Integer)lstParentInfo.get(0)).intValue());
                rslt.setSknKomokuNm((String)lstParentInfo.get(1));
                rslt.setShoriNo((String)lstParentInfo.get(2));
                rslt.setParentSotiId(req.getSotiId());
                rslt.setChildSotiId("");

            } else {
                // 親装置で2件以上であった
                rslt.setInfoRsltCnt(((Integer)lstParentInfo.get(0)).intValue());
                rslt.setSknKomokuNm("");
                rslt.setShoriNo("");
                rslt.setParentSotiId(req.getSotiId());
                rslt.setChildSotiId("");
            }

            if (MHH.isDebug()) {
                MHH.debug("運転状態情報取得処理 end");
            }
    }

    /**
     * <p>[概 要] 診断情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void selectCheckInfo(
            BusinessComponentContext context,
            OpeStatSelectReqMsgBO req,
            OpeStatSelectRsltMsgBO rslt)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException
    {
        if (MHH.isDebug()) {
            MHH.debug("診断情報取得処理 start");
        }
        // 子装置として試験項目情報取得処理
        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 共通情報取得
        String userId = req.getUserId();
        String sotiId = req.getSotiId();

        // 装置階層情報管理取得取得のためのＤＢ検索オブジェクト
        SotiCountSrchBO sotiCountHierarchyBO = new SotiCountSrchBO();

        // ログ出力情報格納
        sotiCountHierarchyBO.setUserId(userId);

        // 装置階層情報管理取得パラメータ格納
        sotiCountHierarchyBO.setSotiId(sotiId);

        // 装置階層情報管理取得処理実行
        SotiHierarchyGetDAO sotiHierarchy = new SotiHierarchyGetDAO();
        if (MHH.isDebug()) {
            MHH.debug("装置階層情報管理取得処理実行パラメータ:userId = " + userId);
            MHH.debug("装置階層情報管理取得処理実行パラメータ:sotiId = " + sotiId);
            MHH.debug("装置階層情報管理取得処理実行:IN ");
        }
        List lstHierarchyInfo = (List) sotiHierarchy.select(conn, sotiCountHierarchyBO);
        if (MHH.isDebug()) {
            MHH.debug("装置階層情報管理取得処理実行:OUT");
        }
        // 装置階層情報管理取得処理実行結果受け取り件数判定
        int lstHierarchyCnt = ((Integer) lstHierarchyInfo.get(0)).intValue();
        if (MHH.isDebug()) {
            MHH.debug("装置階層情報管理取得処理結果:lstHierarchyCnt = " + lstHierarchyCnt);
        }
        // 件数を設定
        rslt.setInfoRsltCnt(lstHierarchyCnt);
        // 試験項目名称
        rslt.setSknKomokuNm("");
        // 処理番号
        rslt.setShoriNo("");
        if (lstHierarchyCnt < 1) {
            // 子装置判定で0件であった
            // 自身を親とみなす
            rslt.setParentSotiId(req.getSotiId());
            rslt.setChildSotiId("");
        } else {
            // 子装置判定で1件であった
            String childWk = StringUtil.rtrim((String)lstHierarchyInfo.get(1));
            // 親と子の装置IDか同じかどうか判定
            if (StringUtil.rtrim(req.getSotiId()).equals(childWk)) {
                // 親と子の装置IDが同じなので自身を親とみなす
                rslt.setParentSotiId(req.getSotiId());
                rslt.setChildSotiId("");
            } else {
                // 抽出装置は子装置である
                rslt.setParentSotiId(childWk);
                rslt.setChildSotiId(req.getSotiId());
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("診断情報取得処理 end");
        }
    }

    /**
     * <p>[概 要] 試験項目情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @return 試験項目情報
     */
    private Collection selectSotiInfo(
            BusinessComponentContext context,
            OpeStatSelectReqMsgBO req,
            OpeStatSelectRsltMsgBO rslt)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException
    {
        List lstSoti = new ArrayList();
        // 試験項目情報取得処理
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 共通情報取得
            String userId = req.getUserId();
            String sotiId = req.getSotiId();

            // 試験項目情報取得のためのＤＢ検索オブジェクト
            SotiCountSrchBO sotiCountBO = new SotiCountSrchBO();

            // ログ出力情報格納
            sotiCountBO.setUserId(userId);

            // 試験項目情報取得パラメータ格納
            sotiCountBO.setSotiId(sotiId);

            // 試験項目情報取得処理実行
            SotiCountGetDAO sotiCountGetDAO = new SotiCountGetDAO();
            if (MHH.isDebug()) {
                MHH.debug("試験項目情報取得処理実行パラメータ:userId = " + userId);
                MHH.debug("試験項目情報取得処理実行パラメータ:sotiId = " + sotiId);
                MHH.debug("試験項目情報取得処理実行:IN ");
            }
            lstSoti = (List) sotiCountGetDAO.select(conn, sotiCountBO);
            if (MHH.isDebug()) {
                MHH.debug("試験項目情報取得処理実行:OUT");
            }
            // 試験項目情報取得処理実行結果受け取り件数判定
            int lstSotiCnt = ((Integer) lstSoti.get(0)).intValue();
            if (MHH.isDebug()) {
                MHH.debug("試験項目情報取得処理結果:lstSotiCnt = " + lstSotiCnt);
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + e.toString());
            }
            throw e;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectSotiInfo success");
        }
        return lstSoti;
    }

    /**
     * <p>[概 要] 装置階層情報管理取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @return 装置階層情報管理情報
     */
    private Collection selectSotiHierarchyInfo(
            BusinessComponentContext context,
            OpeStatSelectReqMsgBO req,
            OpeStatSelectRsltMsgBO rslt)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException
    {
        List lstSotiInfo = new ArrayList();
        List lstHierarchyInfo = new ArrayList();
        // 装置階層情報管理取得処理
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 共通情報取得
            String userId = req.getUserId();
            String sotiId = req.getSotiId();

            // 装置階層情報管理取得取得のためのＤＢ検索オブジェクト
            SotiCountSrchBO sotiCountHierarchyBO = new SotiCountSrchBO();

            // ログ出力情報格納
            sotiCountHierarchyBO.setUserId(userId);

            // 装置階層情報管理取得パラメータ格納
            sotiCountHierarchyBO.setSotiId(sotiId);

            // 装置階層情報管理取得処理実行
            SotiHierarchyGetDAO sotiHierarchy = new SotiHierarchyGetDAO();
            if (MHH.isDebug()) {
                MHH.debug("装置階層情報管理取得処理実行パラメータ:userId = " + userId);
                MHH.debug("装置階層情報管理取得処理実行パラメータ:sotiId = " + sotiId);
                MHH.debug("装置階層情報管理取得処理実行:IN ");
            }
            lstHierarchyInfo = (List) sotiHierarchy.select(conn, sotiCountHierarchyBO);
            if (MHH.isDebug()) {
                MHH.debug("装置階層情報管理取得処理実行:OUT");
            }
            // 装置階層情報管理取得処理実行結果受け取り件数判定
            int lstHierarchyCnt = ((Integer) lstHierarchyInfo.get(0)).intValue();
            if (MHH.isDebug()) {
                MHH.debug("装置階層情報管理取得処理結果:lstHierarchyCnt = " + lstHierarchyCnt);
            }
            if (lstHierarchyCnt > 0) {
                // 子装置である
                // 試験項目情報取得処理実行
                String sotiIdHierarchy = (String)lstHierarchyInfo.get(1);

                // 親と子の装置IDか同じかどうか判定
                if (StringUtil.rtrim(sotiId).equals(StringUtil.rtrim((sotiIdHierarchy)))) {
                    // 親と子の装置IDが同じなので自身を親とみなし0をセットする。
                    lstSotiInfo = new ArrayList();
                    lstSotiInfo.add(new Integer(0));
                    // 試験項目名称
                    lstSotiInfo.add("");
                    // 処理番号
                    lstSotiInfo.add("");
                    // 親監視装置IDを設定
                    lstSotiInfo.add(sotiId);
                    // 子監視装置IDに空文字を設定
                    lstSotiInfo.add("");
                } else {
                    // 試験項目情報取得取得のためのＤＢ検索オブジェクト
                    SotiCountSrchBO sotiCountSrchBO = new SotiCountSrchBO();

                    // ログ出力情報格納
                    sotiCountSrchBO.setUserId(userId);

                    // 試験項目情報管理取得パラメータ格納
                    sotiCountSrchBO.setSotiId(sotiIdHierarchy);

                    SotiCountGetDAO sotiCountGetDAO = new SotiCountGetDAO();
                    if (MHH.isDebug()) {
                        MHH.debug("試験項目情報取得処理実行パラメータ:userId = " + userId);
                        MHH.debug("試験項目情報取得処理実行パラメータ:sotiIdHierarchy = " + sotiIdHierarchy);
                        MHH.debug("試験項目情報取得処理実行:IN ");
                    }
                    lstSotiInfo = (List) sotiCountGetDAO.select(conn, sotiCountSrchBO);
                    if (MHH.isDebug()) {
                        MHH.debug("試験項目情報取得処理実行:OUT");
                    }
                    // 試験項目情報取得処理実行結果受け取り件数判定
                    int lstSotiCnt = ((Integer) lstSotiInfo.get(0)).intValue();
                    if (MHH.isDebug()) {
                        MHH.debug("試験項目情報取得処理結果:lstSotiCnt = " + lstSotiCnt);
                    }
                    // 親監視装置IDを設定
                    lstSotiInfo.add(lstHierarchyInfo.get(1));
                    // 子監視装置IDを設定
                    lstSotiInfo.add(sotiId);
                }
            } else {
                // 0件であったので0をセットする。
                lstSotiInfo = new ArrayList();
                lstSotiInfo.add(new Integer(0));
                // 試験項目名称
                lstSotiInfo.add("");
                // 処理番号
                lstSotiInfo.add("");
                // 親監視装置IDを設定
                lstSotiInfo.add(sotiId);
                // 子監視装置IDに空文字を設定
                lstSotiInfo.add("");
            }

        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + e.toString());
            }
            throw e;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectSotiHierarchyInfo success");
        }
        return lstSotiInfo;
    }
}

/*
 * $Log: OpeStatInfoSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
