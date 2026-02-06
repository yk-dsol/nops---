package jp.co.ntt_f.ops.common.bizcomponent.relatefile;

import java.io.ByteArrayInputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 関連ファイル登録を行うビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 添付ファイルの登録がない場合はこのコンポーネントは呼ばれません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/16 CWK2-0145 SI4 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 * @author 2006/05/16 辻本 雅章 CWK2-0145 SI4 対応により新規作成
 */
public class SComSupportAppendEntryBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportAppendEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "関連ファイル登録";

    /**
     * 対応履歴ID格納変数です。
     */
    private String taiouRID = null;

    /**
     * 連絡･情報配信履歴ID格納変数です。
     */
    private String haisinRID = null;

    /**
     * ファイル名称格納リスト変数です。
     */
    // CWK2-0145 SI4 修正開始
//    private ArrayList fileName = new ArrayList();
    private String[] fileName = new String[0];
    // CWK2-0145 SI4 修正終了

    /**
     * ファイル実体格納リスト変数です。
     */
    // CWK2-0145 SI4 修正開始
//    private HashMap file = new HashMap();
    private byte[][] file = new byte[0][0];
    // CWK2-0145 SI4 修正終了

    /**
     * レコード更新者（ユーザID）格納変数です。
     */
    private String userID = null;

    /**
     * ファイルの長さ格納変数です。
     */
    private int[] fileLength;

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
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportAppendEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SComSupportAppendEntryBC(BusinessComponentContext componentContext) {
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

        // BO
        SComSupportAppendEntryBO reqBo = null;

        try {
            // コネクションの取得をします。
            DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);
            // 電文からリクエストBOを取得
            reqBo = (SComSupportAppendEntryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 対応履歴IDをとりだします。
            taiouRID = reqBo.getTaiouRID();
            // 配信履歴IDをとりだします。
            haisinRID = reqBo.getRenrakuJyouhouHaisinRID();
            // ファイル名称を取り出します。
            fileName = reqBo.getFileName();
            // ファイル実体を取り出します。
            file = reqBo.getFile();
            // ファイルの長さを取り出します。
            fileLength = reqBo.getFileLength();

            // 更新者を登録します。個人ユーザIDが登録されていない場合はユーザIDを登録します。
            if (reqBo.getUserId() == null && reqBo.getPersonalUserId() == null) {
                userID = null;
            } else if (reqBo.getPersonalUserId() != null) {
                userID = reqBo.getPersonalUserId();
            } else if (reqBo.getUserId() != null) {
                userID = reqBo.getUserId();
            }

            int count = 0;

            // ファイル名称リストの数だけinsertSQLを発行します。
            // CWK2-0145 SI4 修正開始
//            for (int i = 0; fileName.size() - 1 >= i; i++) {
            for (int i = 0; fileName.length - 1 >= i; i++) {
            // CWK2-0145 SI4 修正終了
                // BOのインスタンスを作成します。
                SComSupportAppendEntryInsertBO taiouInsBO = new SComSupportAppendEntryInsertBO();
                // ファイル名称をBOセットします。
                // CWK2-0145 SI4 修正開始
//                taiouInsBO.setFileName((String)fileName.get(i));
                taiouInsBO.setFileName(fileName[i]);
                // CWK2-0145 SI4 修正終了
                // 対応履歴IDをセットします。
                taiouInsBO.setTaiouRID(taiouRID);
                // 配信履歴IDをセットします。
                taiouInsBO.setRenrakuJyouhouHaisinRID(haisinRID);
                // ファイル実体をBOにセットします。
                // CWK2-0145 SI4 修正開始
//                taiouInsBO.setFile(new ByteArrayInputStream((byte[])file.get(fileName.get(i))));
                taiouInsBO.setFile(new ByteArrayInputStream(file[i]));
                // CWK2-0145 SI4 修正終了
                // ファイルの長さをBOにセットします。
                taiouInsBO.setFileLength(fileLength[i]);
                // 更新者IDをセットします。
                taiouInsBO.setUserID(userID);

                // insert発行クラスのインスタンスを作成します。
                SComSupportAppendInsertDAO taiouInsDao = new SComSupportAppendInsertDAO();

                // 関連ファイル登録insert文を発行します。
                int ins = taiouInsDao.insert(conn, taiouInsBO);
                count = count + ins;

            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
}

/*
 * $Log: SComSupportAppendEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
