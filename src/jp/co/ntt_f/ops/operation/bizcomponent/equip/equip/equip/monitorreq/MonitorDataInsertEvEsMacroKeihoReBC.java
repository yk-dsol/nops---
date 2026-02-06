package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateReMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＲＥのマクロ警報En更新イベント登録機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class MonitorDataInsertEvEsMacroKeihoReBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataInsertEvEsMacroKeihoReBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataInsertEvEsMacroKeihoReBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥのマクロ警報En更新イベント登録機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataInsertEvEsMacroKeihoReBC(BusinessComponentContext context) {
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

        MonitorDataCreateReMdbMessageBO req = (MonitorDataCreateReMdbMessageBO)
                        context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        DataSakuseiBO dbo = req.getDataSakuseiBO();

        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 更新後・削除データより更新イベントテーブルに登録します。
            insUpdDeleteData(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            req.setProcessResult(ProcessResultConstants.ERROR);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 更新後・削除データより更新イベントテーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void insUpdDeleteData(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 更新後・削除データを取得します。
        EsMacroKeihoSelectUpdDeleteReDAO esMacroKeihoSelInsDao =
                new EsMacroKeihoSelectUpdDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esMacroKeihoSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 削除データを取得します。
            EsMacroKeihoBO selOld = ((MonitorDataSelectOldNewEsMacroKeihoBO)selRow.get(i)).getOldDataList();
            // 更新後データを取得します。
            EsMacroKeihoBO selNew = ((MonitorDataSelectOldNewEsMacroKeihoBO)selRow.get(i)).getNewDataList();

            // データ反映更新イベントテーブル登録を行います。
            if (selOld.getMacroKeihoId() != null && selNew.getMacroKeihoId() == null) {

                // パラメータを設定します。
                EDataSaEventBO resBo1 = new EDataSaEventBO();
                resBo1.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                resBo1.setBillId(null);                              // ビルＩＤ(なし)
                resBo1.setXferId(dbo.getDataSatblId());               // 情報転送装置ＩＤ(データ作成.データ作成対象ＩＤ)
                resBo1.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                resBo1.setKeihouCd(selOld.getKeihouCd());             // 警報内容ＣＤ(削除.警報内容ＣＤ)
                resBo1.setKeihousbtCd(selOld.getKeihousbtCd());       // 警報種別ＣＤ(削除.警報種別ＣＤ)
                resBo1.setKeihoSibtCd(KeihoSibtCdConstants.MACRO);    // 警報識別ＣＤ(4:マクロ警報)
                resBo1.setKeihoSistCd(KeihoSistCdConstants.NON_SETUP); // 警報識別詳細ＣＤ(0:未設定)

                // パラメータに共通項目を追加して、登録処理を行います。
                count += insertEDataEvent(conn, resBo1, dbo);

            } else if (selOld.getMacroKeihoId() != null && selNew.getMacroKeihoId() != null) {

                // パターン２：削除・更新後データ：あり
                // 対応分類ＣＤor警報マスクフラグor停電マスクフラグ：変更あり
                String oldTaioubunruiCd = Integer.toString(selOld.getTaioubunruiCd());
                String newTaioubunruiCd = Integer.toString(selNew.getTaioubunruiCd());
                if (!oldTaioubunruiCd.equals(newTaioubunruiCd)
                        || selOld.getKeihoMskFlg() != selNew.getKeihoMskFlg()
                        || selOld.getTidenmskFlg() != selNew.getTidenmskFlg()) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo2 = new EDataSaEventBO();
                    resBo2.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI); // データ反映区分ＣＤ(203:発生中警報更新)
                    resBo2.setBillId(null);                              // ビルＩＤ(なし)
                    resBo2.setXferId(dbo.getDataSatblId());               // 情報転送装置ＩＤ(データ作成.データ作成対象ＩＤ)
                    resBo2.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                    resBo2.setKeihouCd(selOld.getKeihouCd());             // 警報内容ＣＤ(削除.警報内容ＣＤ)
                    resBo2.setKeihousbtCd(selOld.getKeihousbtCd());       // 警報種別ＣＤ(削除.警報種別ＣＤ)
                    resBo2.setKeihoSibtCd(KeihoSibtCdConstants.MACRO);    // 警報識別ＣＤ(4:マクロ警報)
                    resBo2.setKeihoSistCd(KeihoSistCdConstants.NON_SETUP); // 警報識別詳細ＣＤ(0:未設定)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo2, dbo);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@マクロ警報En削除更新後データ登録 : (" + count + "件)");
        }
    }

    /**
     * <p>[概 要] 共通の登録項目を設定し、更新イベントEn登録処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param bo 登録項目
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     * @return 登録行数
     */
    private int insertEDataEvent(DBConnection conn, EDataSaEventBO bo, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        bo.setDataSakuseiId(dbo.getDataSakuseiId());      // データ作成要求管理ＩＤ
        bo.setDataSaId(dbo.getDataSaId());                // データ作成要求ＩＤ
        bo.setKansiIraiId(dbo.getKansiIraiId());          // 監視依頼ＩＤ
        bo.setDataSasbtCd(dbo.getDataSasbtCd());          // データ作成識別ＣＤ
        bo.setDataSatblId(dbo.getDataSatblId());          // データ作成対象ＩＤ
        bo.setRecUpdateId(dbo.getUserId());               // レコード更新者

        // 登録処理を行います。
        EDataSaEventInsertDAO dataSaEvInsDao =
            new EDataSaEventInsertDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = dataSaEvInsDao.insert(conn, bo);
        return count;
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
 * $Log: MonitorDataInsertEvEsMacroKeihoReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
