package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.FileUtils;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] WKテーブル及びCSVファイルを削除するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */
public final class GetDataDeleteCsvWkBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataDeleteCsvWkBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(GetDataDeleteCsvWkBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定期取得ＣＳＶファイルＷＫテーブル削除機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetDataDeleteCsvWkBC(BusinessComponentContext context) {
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

        DBConnection conn = null;
        DistrbGroupJudgeBO distrbBo = null;
        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            distrbBo = (DistrbGroupJudgeBO) context.get(DistrbGroupJudgeBO.PARAM_KEY);

            // CSVファイル
            ArrayList filename = new ArrayList();

            if (distrbBo.isUntenTmBattNm()) {

                filename.add(req.getKansiCSVFileName());
                filename.add(req.getTikiCSVFileName());
                filename.add(req.getKanCSVFileName());
                filename.add(req.getSotiengCSVFileName());
                filename.add(req.getSotihCSVFileName());
                filename.add(req.getHojiCSVFileName());
                filename.add(req.getKskCSVFileName());
                filename.add(req.getBattCSVFileName());
            }

            if (distrbBo.isKikibillTokuteiFlgSagyo()) {

                filename.add(req.getTokuteiCSVFileName());
                filename.add(req.getSguyoteiCSVFileName());
            }

            if (distrbBo.isSotiKyokyu()) {

                filename.add(req.getSotiCSVFileName());
            }

            if (distrbBo.isKikibillGyksotiFlg()) {

                filename.add(req.getGyksotiCSVFileName());
            }

            deleteCSV(filename);

            // WKテーブル
            ArrayList tablename = new ArrayList();
            if (distrbBo.isUntenTmBattNm()) {

                tablename.add("TW_KANSIKOSEI");                      // 監視設備構成
                tablename.add("TW_TIKIINFO");                        // 地気
                tablename.add("TW_KANSI");                           // 監視設備
                tablename.add("TW_SOTI_ENGINE");                     // 装置・エンジン情報
                tablename.add("TW_SOTI_H");                          // 装置情報
                tablename.add("TW_HOJI_KANRI");                      // 耐用保持時間管理
                tablename.add("TW_KSK_SETTEI");                      // 計測対象収容情報
                tablename.add("TW_BATT_INFO");                       // 蓄電池情報
            }

            if (distrbBo.isKikibillTokuteiFlgSagyo()) {

                tablename.add("TW_TOKUTEISAGYO");                    // 特定作業
                tablename.add("TW_SGUYOTEI");                        // 作業予定
            }

            if (distrbBo.isSotiKyokyu()) {

                tablename.add("TW_SOTI_KYOKYU");                     // 装置・供給先対応
            }

            if (distrbBo.isKikibillGyksotiFlg()) {

                tablename.add("TW_GYKSOTI");                         // 業拡本体装置情報
            }

            deleteWkTable(conn, req, tablename);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (Exception e) {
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
     * <p>[概 要] CSVファイルを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fileList CSVファイル名リスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    public void deleteCSV(ArrayList fileList)
        throws BusinessComponentException, EscapeBusinessComponentException {

        for (int i = 0; i < fileList.size(); i++) {

            String csvName = (String) fileList.get(i);
            try {
                if (!(csvName == null)) {
                    FileUtils.deleteRecursive(new File(csvName));
                    if (MHH.isDebug()) {
                        MHH.debug("◇CSVファイル◇削除ファイル名 = " + csvName);
                    }
                }
            } catch (Exception e) {
                AbstractCsMessage mdbBo = (AbstractCsMessage)
                    this.getBusinessComponentContext().get(ICsMessage.REQUEST_MESSAGE_KEY);
                EquipLogUtil.writeFatalLog(FUNCTION_NAME, mdbBo.getUserId(), e);
            }
        }
    }

    /**
     * <p>[概 要] WKテーブルのデータを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @param tableList テーブル名リスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    public void deleteWkTable(DBConnection conn, GetDataReflectMdbMessageBO mdbBo, ArrayList tableList)
        throws BusinessComponentException, EscapeBusinessComponentException {

        for (int i = 0; i < tableList.size(); i++) {

            String tableName = (String)tableList.get(i);
            WkTableDeleteDAO wkTableDelDao = new WkTableDeleteDAO(tableName);

            try {
                int count = wkTableDelDao.delete(conn, mdbBo);
                if (MHH.isDebug()) {
                    MHH.debug("◇ワークテーブル削除(" + tableName + ")◇件数 = " + count);
                }
            } catch (SQLException e) {
                EquipLogUtil.writeFatalLog(FUNCTION_NAME, mdbBo.getUserId(), e);
            }
        }
    }
}
/*
 * $Log: GetDataDeleteCsvWkBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
