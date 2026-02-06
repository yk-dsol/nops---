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
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTaisyoFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＲＥの計測En更新イベント登録機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/05 CWK2-0139 SI4 対応。
 *            2007/01/31 CWK2-0056S後 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/04/05 鈴木 加奈 CWK2-0139 SI4 故障対応
 * @author 2007/01/31 中村 哲也 CWK2-0056 S後 故障対応
 */
public final class MonitorDataInsertEvEsKeisokuReBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataInsertEvEsKeisokuReBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataInsertEvEsKeisokuReBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥの計測En更新イベント登録機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataInsertEvEsKeisokuReBC(BusinessComponentContext context) {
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

            // CWK2-0139 SI4 修正開始
            // 更新前・更新後データより更新イベントテーブルに登録します。
            insUpdateBeforeAfterData(conn, dbo);
            // CWK2-0139 SI4 修正終了

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            req.setProcessResult(ProcessResultConstants.ERROR);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 更新前・更新後データより更新イベントテーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/04/05 CWK2-0139 SI4修正により追加。
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void insUpdateBeforeAfterData(DBConnection conn, DataSakuseiBO dbo)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 更新前・更新後データを取得します。
        EsKeisokuSelectUpdBeforeAfterReDAO esKeisokuSelInsDao =
                new EsKeisokuSelectUpdBeforeAfterReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esKeisokuSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 更新前データを取得します。
            EsKeisokuBO befBo = ((MonitorDataSelectOldNewEsKeisokuBO)selRow.get(i)).getOldDataList();
            // 更新後データを取得します。
            EsKeisokuBO aftBo = ((MonitorDataSelectOldNewEsKeisokuBO)selRow.get(i)).getNewDataList();

            /*
             * 更新前データあり
             * 更新後データありの場合
             */
            if (befBo.getKeisokuId() != null && aftBo.getKeisokuId() != null) {

                String oldKeisokuNo = Integer.toString(befBo.getKeisokuNo());
                String newKeisokuNo = Integer.toString(aftBo.getKeisokuNo());
                /*
                 * 情報転送装置ＩＤ
                 * 監視装置ＩＤ
                 * 計測端子番号
                 * 計測内容ＣＤ
                 * いずれかが変更されている場合
                 */
                if (!befBo.getXferId().equals(aftBo.getXferId())
                        || !befBo.getSotiId().equals(aftBo.getSotiId())
                        || !oldKeisokuNo.equals(newKeisokuNo)
                        || befBo.getKeisokuCd() != aftBo.getKeisokuCd()) {

                    // 監視上限しきい値対象フラグ：対象の場合
                    if (befBo.getKnUpFlg() == CTaisyoFlgConstants.FLAG_ON) {

                        // パラメータを設定します。
                        EDataSaEventBO resBo5 = new EDataSaEventBO();
                        resBo5.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                        resBo5.setBillId(null);                              // ビルＩＤ(なし)
                        resBo5.setXferId(befBo.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo5.setSotiId(befBo.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo5.setKeihouCd(befBo.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo5.setKeihousbtCd(befBo.getKnUpKhsbtCd());       // 警報種別ＣＤ(削除.監視上限しきい値警報種別)
                        resBo5.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo5.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MAX);   // 警報識別詳細ＣＤ(1:監視上限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo5, dbo);
                    }

                    // 監視下限しきい値対象フラグ：対象の場合
                    if (befBo.getKnDnFlg() == CTaisyoFlgConstants.FLAG_ON) {

                        // パラメータを設定します。
                        EDataSaEventBO resBo6 = new EDataSaEventBO();
                        resBo6.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                        resBo6.setBillId(null);                              // ビルＩＤ(なし)
                        resBo6.setXferId(befBo.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo6.setSotiId(befBo.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo6.setKeihouCd(befBo.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo6.setKeihousbtCd(befBo.getKnDnKhsbtCd());       // 警報種別ＣＤ(削除.監視下限しきい値警報種別)
                        resBo6.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo6.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MIN);   // 警報識別詳細ＣＤ(2:監視下限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo6, dbo);
                    }

                    // 保全上限しきい値対象フラグ：対象の場合
                    if (befBo.getHzUpFlg() == CTaisyoFlgConstants.FLAG_ON) {

                        // パラメータを設定します。
                        EDataSaEventBO resBo7 = new EDataSaEventBO();
                        resBo7.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                        resBo7.setBillId(null);                              // ビルＩＤ(なし)
                        resBo7.setXferId(befBo.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo7.setSotiId(befBo.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo7.setKeihouCd(befBo.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo7.setKeihousbtCd(befBo.getHzUpKhsbtCd());       // 警報種別ＣＤ(削除.保全上限しきい値警報種別)
                        resBo7.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo7.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MAX);   // 警報識別詳細ＣＤ(3:保全上限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo7, dbo);
                    }

                    // 保全下限しきい値対象フラグ：対象の場合
                    if (befBo.getHzDnFlg() == CTaisyoFlgConstants.FLAG_ON) {

                        // パラメータを設定します。
                        EDataSaEventBO resBo8 = new EDataSaEventBO();
                        resBo8.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                        resBo8.setBillId(null);                              // ビルＩＤ(なし)
                        resBo8.setXferId(befBo.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo8.setSotiId(befBo.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo8.setKeihouCd(befBo.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo8.setKeihousbtCd(befBo.getHzDnKhsbtCd());       // 警報種別ＣＤ(削除.保全下限しきい値警報種別)
                        resBo8.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo8.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MIN);   // 警報識別詳細ＣＤ(4:保全下限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo8, dbo);
                    }
                } else {
                    /*
                     * 情報転送装置ＩＤ
                     * 監視装置ＩＤ
                     * 計測端子番号
                     * 計測内容ＣＤ
                     * いずれも変更されていない場合
                     */
                    // データ比較用文字列
                    String oldKnUpKhsbtCd = Integer.toString(befBo.getKnUpKhsbtCd());
                    String newKnUpKhsbtCd = Integer.toString(aftBo.getKnUpKhsbtCd());
                    String oldKnDnKhsbtCd = Integer.toString(befBo.getKnDnKhsbtCd());
                    String newKnDnKhsbtCd = Integer.toString(aftBo.getKnDnKhsbtCd());
                    String oldHzUpKhsbtCd = Integer.toString(befBo.getHzUpKhsbtCd());
                    String newHzUpKhsbtCd = Integer.toString(aftBo.getHzUpKhsbtCd());
                    String oldHzDnKhsbtCd = Integer.toString(befBo.getHzDnKhsbtCd());
                    String newHzDnKhsbtCd = Integer.toString(aftBo.getHzDnKhsbtCd());
                    String oldKnUpThbriCd = Integer.toString(befBo.getKnUpThbriCd());
                    String newKnUpThbriCd = Integer.toString(aftBo.getKnUpThbriCd());
                    String oldKnDnThbriCd = Integer.toString(befBo.getKnDnThbriCd());
                    String newKnDnThbriCd = Integer.toString(aftBo.getKnDnThbriCd());
                    String oldHzUpThbriCd = Integer.toString(befBo.getHzUpThbriCd());
                    String newHzUpThbriCd = Integer.toString(aftBo.getHzUpThbriCd());
                    String oldHzDnThbriCd = Integer.toString(befBo.getHzDnThbriCd());
                    String newHzDnThbriCd = Integer.toString(aftBo.getHzDnThbriCd());
                    String oldKnUpMaskFlg = Integer.toString(befBo.getKnUpMaskFlg());
                    String newKnUpMaskFlg = Integer.toString(aftBo.getKnUpMaskFlg());
                    String oldKnDnMaskFlg = Integer.toString(befBo.getKnDnMaskFlg());
                    String newKnDnMaskFlg = Integer.toString(aftBo.getKnDnMaskFlg());
                    String oldHzUpMaskFlg = Integer.toString(befBo.getHzUpMaskFlg());
                    String newHzUpMaskFlg = Integer.toString(aftBo.getHzUpMaskFlg());
                    String oldHzDnMaskFlg = Integer.toString(befBo.getHzDnMaskFlg());
                    String newHzDnMaskFlg = Integer.toString(aftBo.getHzDnMaskFlg());
                    String oldKnUpTmaskFlg = Integer.toString(befBo.getKnUpTmaskFlg());
                    String newKnUpTmaskFlg = Integer.toString(aftBo.getKnUpTmaskFlg());
                    String oldKnDnTmaskFlg = Integer.toString(befBo.getKnDnTmaskFlg());
                    String newKnDnTmaskFlg = Integer.toString(aftBo.getKnDnTmaskFlg());
                    String oldHzUpTmaskFlg = Integer.toString(befBo.getHzUpTmaskFlg());
                    String newHzUpTmaskFlg = Integer.toString(aftBo.getHzUpTmaskFlg());
                    String oldHzDnTmaskFlg = Integer.toString(befBo.getHzDnTmaskFlg());
                    String newHzDnTmaskFlg = Integer.toString(aftBo.getHzDnTmaskFlg());

                    // CWK2-0056S後 修正開始
                    //// 監視上限しきい値対象フラグ：対象
                    //// 監視上限しきい値警報種別ＣＤ：変更ありの場合
                    //if (befBo.getKnUpFlg() == CTaisyoFlgConstants.FLAG_ON
                    //        && !oldKnUpKhsbtCd.equals(newKnUpKhsbtCd)) {
                    // 監視上限しきい値対象フラグ：対象
                    // 監視上限しきい値警報種別ＣＤ：変更あり、または監視上限しきい値対象フラグ：対象外の場合
                    if (befBo.getKnUpFlg() == CTaisyoFlgConstants.FLAG_ON
                            && (!oldKnUpKhsbtCd.equals(newKnUpKhsbtCd)
                                    || aftBo.getKnUpFlg() != CTaisyoFlgConstants.FLAG_ON)) {
                    // CWK2-0056S後 修正終了

                        // パラメータを設定します。
                        EDataSaEventBO resBo9 = new EDataSaEventBO();
                        resBo9.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                        resBo9.setBillId(null);                              // ビルＩＤ(なし)
                        resBo9.setXferId(befBo.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo9.setSotiId(befBo.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo9.setKeihouCd(befBo.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo9.setKeihousbtCd(befBo.getKnUpKhsbtCd());       // 警報種別ＣＤ(削除.監視上限しきい値警報種別)
                        resBo9.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo9.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MAX);   // 警報識別詳細ＣＤ(1:監視上限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo9, dbo);
                    }

                    // CWK2-0056S後 修正開始
                    //// 監視下限しきい値対象フラグ：対象
                    //// 監視下限しきい値警報種別ＣＤ：変更ありの場合
                    //if (befBo.getKnDnFlg() == CTaisyoFlgConstants.FLAG_ON
                    //        && !oldKnDnKhsbtCd.equals(newKnDnKhsbtCd)) {
                    // 監視下限しきい値対象フラグ：対象
                    // 監視下限しきい値警報種別ＣＤ：変更あり、または監視下限しきい値対象フラグ：対象外の場合
                    if (befBo.getKnDnFlg() == CTaisyoFlgConstants.FLAG_ON
                            && (!oldKnDnKhsbtCd.equals(newKnDnKhsbtCd)
                                    || aftBo.getKnDnFlg() != CTaisyoFlgConstants.FLAG_ON)) {
                    // CWK2-0056S後 修正終了

                        // パラメータを設定します。
                        EDataSaEventBO resBo10 = new EDataSaEventBO();
                        resBo10.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                        resBo10.setBillId(null);                              // ビルＩＤ(なし)
                        resBo10.setXferId(befBo.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo10.setSotiId(befBo.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo10.setKeihouCd(befBo.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo10.setKeihousbtCd(befBo.getKnDnKhsbtCd());       // 警報種別ＣＤ(削除.監視下限しきい値警報種別)
                        resBo10.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo10.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MIN);   // 警報識別詳細ＣＤ(2:監視下限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo10, dbo);
                    }

                    // CWK2-0056S後 修正開始
                    //// 保全上限しきい値対象フラグ：対象
                    //// 保全上限しきい値警報種別ＣＤ：変更ありの場合
                    //if (befBo.getHzUpFlg() == CTaisyoFlgConstants.FLAG_ON
                    //        && !oldHzUpKhsbtCd.equals(newHzUpKhsbtCd)) {
                    // 保全上限しきい値対象フラグ：対象
                    // 保全上限しきい値警報種別ＣＤ：変更あり、または保全上限しきい値対象フラグ：対象外の場合
                    if (befBo.getHzUpFlg() == CTaisyoFlgConstants.FLAG_ON
                            && (!oldHzUpKhsbtCd.equals(newHzUpKhsbtCd)
                                    || aftBo.getHzUpFlg() != CTaisyoFlgConstants.FLAG_ON)) {
                    // CWK2-0056S後 修正終了

                        // パラメータを設定します。
                        EDataSaEventBO resBo11 = new EDataSaEventBO();
                        resBo11.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                        resBo11.setBillId(null);                              // ビルＩＤ(なし)
                        resBo11.setXferId(befBo.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo11.setSotiId(befBo.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo11.setKeihouCd(befBo.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo11.setKeihousbtCd(befBo.getHzUpKhsbtCd());       // 警報種別ＣＤ(削除.保全上限しきい値警報種別)
                        resBo11.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo11.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MAX);   // 警報識別詳細ＣＤ(3:保全上限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo11, dbo);
                    }

                    // CWK2-0056S後 修正開始
                    //// 保全下限しきい値対象フラグ：対象
                    //// 保全下限しきい値警報種別ＣＤ：変更ありの場合
                    //if (befBo.getHzDnFlg() == CTaisyoFlgConstants.FLAG_ON
                    //        && !oldHzDnKhsbtCd.equals(newHzDnKhsbtCd)) {
                    // 保全下限しきい値対象フラグ：対象
                    // 保全下限しきい値警報種別ＣＤ：変更あり、または保全下限しきい値対象フラグ：対象外の場合
                    if (befBo.getHzDnFlg() == CTaisyoFlgConstants.FLAG_ON
                            && (!oldHzDnKhsbtCd.equals(newHzDnKhsbtCd)
                                    || aftBo.getHzDnFlg() != CTaisyoFlgConstants.FLAG_ON)) {
                    // CWK2-0056S後 修正終了

                        // パラメータを設定します。
                        EDataSaEventBO resBo12 = new EDataSaEventBO();
                        resBo12.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                        resBo12.setBillId(null);                              // ビルＩＤ(なし)
                        resBo12.setXferId(befBo.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo12.setSotiId(befBo.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo12.setKeihouCd(befBo.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo12.setKeihousbtCd(befBo.getHzDnKhsbtCd());       // 警報種別ＣＤ(削除.保全下限しきい値警報種別)
                        resBo12.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo12.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MIN);   // 警報識別詳細ＣＤ(4:保全下限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo12, dbo);
                    }

                    // 監視上限しきい値対象フラグ：対象
                    // 監視上限しきい値警報種別ＣＤ：変更なし
                    // しきい値対応分類ＣＤorしきい値作業警報マスクフラグorしきい値停電マスクフラグ：変更ありの場合
                    if (befBo.getKnUpFlg() == CTaisyoFlgConstants.FLAG_ON
                            && oldKnUpKhsbtCd.equals(newKnUpKhsbtCd)
                            && (!oldKnUpThbriCd.equals(newKnUpThbriCd)
                                    || !oldKnUpMaskFlg.equals(newKnUpMaskFlg)
                                    || !oldKnUpTmaskFlg.equals(newKnUpTmaskFlg))) {

                        EDataSaEventBO resBo13 = new EDataSaEventBO();

                        // パラメータを設定します。
                        resBo13.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);  // データ反映区分ＣＤ(203)
                        resBo13.setBillId(null);                                        // ビルＩＤ(なし)
                        resBo13.setXferId(befBo.getXferId());                          // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo13.setSotiId(befBo.getSotiId());                          // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo13.setKeihouCd(befBo.getKeisokuCd());                     // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo13.setKeihousbtCd(befBo.getKnUpKhsbtCd());                // 警報種別ＣＤ(削除.監視上限しきい値警報種別)
                        resBo13.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo13.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MAX);       // 警報識別詳細ＣＤ(1:監視上限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo13, dbo);
                    }

                    // 監視下限しきい値対象フラグ：対象
                    // 監視下限しきい値警報種別ＣＤ：変更なし
                    // しきい値対応分類ＣＤorしきい値作業警報マスクフラグorしきい値停電マスクフラグ：変更ありの場合
                    if (befBo.getKnDnFlg() == CTaisyoFlgConstants.FLAG_ON
                            && oldKnDnKhsbtCd.equals(newKnDnKhsbtCd)
                            && (!oldKnDnThbriCd.equals(newKnDnThbriCd)
                                    || !oldKnDnMaskFlg.equals(newKnDnMaskFlg)
                                    || !oldKnDnTmaskFlg.equals(newKnDnTmaskFlg))) {

                        EDataSaEventBO resBo14 = new EDataSaEventBO();

                        // パラメータを設定します。
                        resBo14.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);  // データ反映区分ＣＤ(203)
                        resBo14.setBillId(null);                                        // ビルＩＤ(なし)
                        resBo14.setXferId(befBo.getXferId());                          // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo14.setSotiId(befBo.getSotiId());                          // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo14.setKeihouCd(befBo.getKeisokuCd());                     // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo14.setKeihousbtCd(befBo.getKnDnKhsbtCd());                // 警報種別ＣＤ(削除.監視下限しきい値警報種別)
                        resBo14.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo14.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MIN);       // 警報識別詳細ＣＤ(2:監視下限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo14, dbo);
                    }

                    // 保全上限しきい値対象フラグ：対象の場合
                    // 保全上限しきい値警報種別ＣＤ：変更なし
                    // しきい値対応分類ＣＤorしきい値作業警報マスクフラグorしきい値停電マスクフラグ：変更ありの場合
                    if (befBo.getHzUpFlg() == CTaisyoFlgConstants.FLAG_ON
                            && oldHzUpKhsbtCd.equals(newHzUpKhsbtCd)
                            && (!oldHzUpThbriCd.equals(newHzUpThbriCd)
                                    || !oldHzUpMaskFlg.equals(newHzUpMaskFlg)
                                    || !oldHzUpTmaskFlg.equals(newHzUpTmaskFlg))) {

                        EDataSaEventBO resBo15 = new EDataSaEventBO();

                        // パラメータを設定します。
                        resBo15.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);  // データ反映区分ＣＤ(203)
                        resBo15.setBillId(null);                                        // ビルＩＤ(なし)
                        resBo15.setXferId(befBo.getXferId());                          // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo15.setSotiId(befBo.getSotiId());                          // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo15.setKeihouCd(befBo.getKeisokuCd());                     // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo15.setKeihousbtCd(befBo.getHzUpKhsbtCd());                // 警報種別ＣＤ(削除.保全上限しきい値警報種別)
                        resBo15.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo15.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MAX);   // 警報識別詳細ＣＤ(3:保全上限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo15, dbo);
                    }

                    // 保全下限しきい値対象フラグ：対象
                    // 保全下限しきい値警報種別ＣＤ：変更なし
                    // しきい値対応分類ＣＤorしきい値作業警報マスクフラグorしきい値停電マスクフラグ：変更ありの場合
                    if (befBo.getHzDnFlg() == CTaisyoFlgConstants.FLAG_ON
                            && oldHzDnKhsbtCd.equals(newHzDnKhsbtCd)
                            && (!oldHzDnThbriCd.equals(newHzDnThbriCd)
                                    || !oldHzDnMaskFlg.equals(newHzDnMaskFlg)
                                    || !oldHzDnTmaskFlg.equals(newHzDnTmaskFlg))) {

                        EDataSaEventBO resBo16 = new EDataSaEventBO();

                        // パラメータを設定します。
                        resBo16.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);  // データ反映区分ＣＤ(203)
                        resBo16.setBillId(null);                                        // ビルＩＤ(なし)
                        resBo16.setXferId(befBo.getXferId());                          // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo16.setSotiId(befBo.getSotiId());                          // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo16.setKeihouCd(befBo.getKeisokuCd());                     // 警報内容ＣＤ(削除.計測内容ＣＤ)
                        resBo16.setKeihousbtCd(befBo.getHzDnKhsbtCd());                // 警報種別ＣＤ(削除.保全下限しきい値警報種別)
                        resBo16.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別ＣＤ(2:計測しきい値警報)
                        resBo16.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MIN);   // 警報識別詳細ＣＤ(4:保全下限)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo16, dbo);
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@計測En更新前更新後データ登録 : (" + count + "件)");
        }
    }

    /**
     * <p>[概 要] 更新後・削除データより更新イベントテーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/04/05 CWK2-0139 SI4 対応。
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void insUpdDeleteData(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 更新後・削除データを取得します。
        EsKeisokuSelectUpdDeleteReDAO esKeisokuSelInsDao =
                new EsKeisokuSelectUpdDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esKeisokuSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 削除データを取得します。
            EsKeisokuBO selOld = ((MonitorDataSelectOldNewEsKeisokuBO)selRow.get(i)).getOldDataList();
            // 更新後データを取得します。
            EsKeisokuBO selNew = ((MonitorDataSelectOldNewEsKeisokuBO)selRow.get(i)).getNewDataList();

            // データ反映更新イベントテーブル登録を行います。
            if (selOld.getKeisokuId() != null && selNew.getKeisokuId() == null) {

                // パターン１：削除データ：あり、更新後データ：なし、監視上限しきい値対象フラグ：対象の場合
                if (selOld.getKnUpFlg() == CTaisyoFlgConstants.FLAG_ON) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo1 = new EDataSaEventBO();
                    resBo1.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                    resBo1.setBillId(null);                              // ビルＩＤ(なし)
                    resBo1.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                    resBo1.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                    resBo1.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                    resBo1.setKeihousbtCd(selOld.getKnUpKhsbtCd());       // 警報種別ＣＤ(削除.監視上限しきい値警報種別)
                    resBo1.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                    resBo1.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MAX);   // 警報識別詳細ＣＤ(1:監視上限)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo1, dbo);
                }

                // パターン２：削除データ：あり、更新後データ：なし、監視下限しきい値対象フラグ：対象の場合
                if (selOld.getKnDnFlg() == CTaisyoFlgConstants.FLAG_ON) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo2 = new EDataSaEventBO();
                    resBo2.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                    resBo2.setBillId(null);                              // ビルＩＤ(なし)
                    resBo2.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                    resBo2.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                    resBo2.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                    resBo2.setKeihousbtCd(selOld.getKnDnKhsbtCd());       // 警報種別ＣＤ(削除.監視下限しきい値警報種別)
                    resBo2.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                    resBo2.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MIN);   // 警報識別詳細ＣＤ(2:監視下限)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo2, dbo);
                }

                // パターン３：削除データ：あり、更新後データ：なし、保全上限しきい値対象フラグ：対象の場合
                if (selOld.getHzUpFlg() == CTaisyoFlgConstants.FLAG_ON) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo3 = new EDataSaEventBO();
                    resBo3.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                    resBo3.setBillId(null);                              // ビルＩＤ(なし)
                    resBo3.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                    resBo3.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                    resBo3.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                    resBo3.setKeihousbtCd(selOld.getHzUpKhsbtCd());       // 警報種別ＣＤ(削除.保全上限しきい値警報種別)
                    resBo3.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                    resBo3.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MAX);   // 警報識別詳細ＣＤ(3:保全上限)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo3, dbo);
                }

                // パターン４：削除データ：あり、更新後データ：なし、保全下限しきい値対象フラグ：対象の場合
                if (selOld.getHzDnFlg() == CTaisyoFlgConstants.FLAG_ON) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo4 = new EDataSaEventBO();
                    resBo4.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                    resBo4.setBillId(null);                              // ビルＩＤ(なし)
                    resBo4.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                    resBo4.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                    resBo4.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
                    resBo4.setKeihousbtCd(selOld.getHzDnKhsbtCd());       // 警報種別ＣＤ(削除.保全下限しきい値警報種別)
                    resBo4.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
                    resBo4.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MIN);   // 警報識別詳細ＣＤ(4:保全下限)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo4, dbo);
                }
            // CWK2-0139 SI4 削除開始
//            } else if (selOld.getKeisokuId() != null && selNew.getKeisokuId() != null) {
//
//                String oldKeisokuNo = Integer.toString(selOld.getKeisokuNo());
//                String newKeisokuNo = Integer.toString(selNew.getKeisokuNo());
//                if (!(selOld.getSotiId().equals(selNew.getSotiId()))
//                        || !oldKeisokuNo.equals(newKeisokuNo)
//                        || selOld.getKeisokuCd() != selNew.getKeisokuCd()) {
//
//                    // パターン５：削除・更新後データ：あり、監視上限しきい値対象フラグ：対象
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更あり
//                    if (selOld.getKnUpFlg() == CTaisyoFlgConstants.FLAG_ON) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo5 = new EDataSaEventBO();
//                        resBo5.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
//                        resBo5.setBillId(null);                              // ビルＩＤ(なし)
//                        resBo5.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo5.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo5.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo5.setKeihousbtCd(selOld.getKnUpKhsbtCd());       // 警報種別ＣＤ(削除.監視上限しきい値警報種別)
//                        resBo5.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo5.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MAX);   // 警報識別詳細ＣＤ(1:監視上限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo5, dbo);
//                    }
//
//                    // パターン６：削除・更新後データ：あり、監視下限しきい値対象フラグ：対象
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更あり
//                    if (selOld.getKnDnFlg() == CTaisyoFlgConstants.FLAG_ON) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo6 = new EDataSaEventBO();
//                        resBo6.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
//                        resBo6.setBillId(null);                              // ビルＩＤ(なし)
//                        resBo6.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo6.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo6.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo6.setKeihousbtCd(selOld.getKnDnKhsbtCd());       // 警報種別ＣＤ(削除.監視下限しきい値警報種別)
//                        resBo6.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo6.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MIN);   // 警報識別詳細ＣＤ(2:監視下限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo6, dbo);
//                    }
//
//                    // パターン７：削除・更新後データ：あり、保全上限しきい値対象フラグ：対象の場合
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更あり
//                    if (selOld.getHzUpFlg() == CTaisyoFlgConstants.FLAG_ON) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo7 = new EDataSaEventBO();
//                        resBo7.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
//                        resBo7.setBillId(null);                              // ビルＩＤ(なし)
//                        resBo7.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo7.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo7.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo7.setKeihousbtCd(selOld.getHzUpKhsbtCd());       // 警報種別ＣＤ(削除.保全上限しきい値警報種別)
//                        resBo7.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo7.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MAX);   // 警報識別詳細ＣＤ(3:保全上限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo7, dbo);
//                    }
//
//                    // パターン８：削除・更新後データ：あり、保全下限しきい値対象フラグ：対象の場合
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更あり
//                    if (selOld.getHzDnFlg() == CTaisyoFlgConstants.FLAG_ON) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo8 = new EDataSaEventBO();
//                        resBo8.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
//                        resBo8.setBillId(null);                              // ビルＩＤ(なし)
//                        resBo8.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo8.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo8.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo8.setKeihousbtCd(selOld.getHzDnKhsbtCd());       // 警報種別ＣＤ(削除.保全下限しきい値警報種別)
//                        resBo8.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo8.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MIN);   // 警報識別詳細ＣＤ(4:保全下限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo8, dbo);
//                    }
//                } else {
//
//                    // データ比較用文字列
//                    String oldKnUpKhsbtCd = Integer.toString(selOld.getKnUpKhsbtCd());
//                    String newKnUpKhsbtCd = Integer.toString(selNew.getKnUpKhsbtCd());
//                    String oldKnDnKhsbtCd = Integer.toString(selOld.getKnDnKhsbtCd());
//                    String newKnDnKhsbtCd = Integer.toString(selNew.getKnDnKhsbtCd());
//                    String oldHzUpKhsbtCd = Integer.toString(selOld.getHzUpKhsbtCd());
//                    String newHzUpKhsbtCd = Integer.toString(selNew.getHzUpKhsbtCd());
//                    String oldHzDnKhsbtCd = Integer.toString(selOld.getHzDnKhsbtCd());
//                    String newHzDnKhsbtCd = Integer.toString(selNew.getHzDnKhsbtCd());
//                    String oldKnUpThbriCd = Integer.toString(selOld.getKnUpThbriCd());
//                    String newKnUpThbriCd = Integer.toString(selNew.getKnUpThbriCd());
//                    String oldKnDnThbriCd = Integer.toString(selOld.getKnDnThbriCd());
//                    String newKnDnThbriCd = Integer.toString(selNew.getKnDnThbriCd());
//                    String oldHzUpThbriCd = Integer.toString(selOld.getHzUpThbriCd());
//                    String newHzUpThbriCd = Integer.toString(selNew.getHzUpThbriCd());
//                    String oldHzDnThbriCd = Integer.toString(selOld.getHzDnThbriCd());
//                    String newHzDnThbriCd = Integer.toString(selNew.getHzDnThbriCd());
//                    String oldKnUpMaskFlg = Integer.toString(selOld.getKnUpMaskFlg());
//                    String newKnUpMaskFlg = Integer.toString(selNew.getKnUpMaskFlg());
//                    String oldKnDnMaskFlg = Integer.toString(selOld.getKnDnMaskFlg());
//                    String newKnDnMaskFlg = Integer.toString(selNew.getKnDnMaskFlg());
//                    String oldHzUpMaskFlg = Integer.toString(selOld.getHzUpMaskFlg());
//                    String newHzUpMaskFlg = Integer.toString(selNew.getHzUpMaskFlg());
//                    String oldHzDnMaskFlg = Integer.toString(selOld.getHzDnMaskFlg());
//                    String newHzDnMaskFlg = Integer.toString(selNew.getHzDnMaskFlg());
//                    String oldKnUpTmaskFlg = Integer.toString(selOld.getKnUpTmaskFlg());
//                    String newKnUpTmaskFlg = Integer.toString(selNew.getKnUpTmaskFlg());
//                    String oldKnDnTmaskFlg = Integer.toString(selOld.getKnDnTmaskFlg());
//                    String newKnDnTmaskFlg = Integer.toString(selNew.getKnDnTmaskFlg());
//                    String oldHzUpTmaskFlg = Integer.toString(selOld.getHzUpTmaskFlg());
//                    String newHzUpTmaskFlg = Integer.toString(selNew.getHzUpTmaskFlg());
//                    String oldHzDnTmaskFlg = Integer.toString(selOld.getHzDnTmaskFlg());
//                    String newHzDnTmaskFlg = Integer.toString(selNew.getHzDnTmaskFlg());
//                    // パターン９：削除・更新後データ：あり、監視上限しきい値対象フラグ：対象
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更なし
//                    // 監視上限しきい値警報種別ＣＤ：変更あり
//                    if (selOld.getKnUpFlg() == CTaisyoFlgConstants.FLAG_ON
//                            && !oldKnUpKhsbtCd.equals(newKnUpKhsbtCd)) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo9 = new EDataSaEventBO();
//                        resBo9.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
//                        resBo9.setBillId(null);                              // ビルＩＤ(なし)
//                        resBo9.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo9.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo9.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo9.setKeihousbtCd(selOld.getKnUpKhsbtCd());       // 警報種別ＣＤ(削除.監視上限しきい値警報種別)
//                        resBo9.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo9.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MAX);   // 警報識別詳細ＣＤ(1:監視上限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo9, dbo);
//                    }
//
//                    // パターン１０：削除・更新後データ：あり、監視下限しきい値対象フラグ：対象
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更なし
//                    // 監視下限しきい値警報種別ＣＤ：変更あり
//                    if (selOld.getKnDnFlg() == CTaisyoFlgConstants.FLAG_ON
//                            && !oldKnDnKhsbtCd.equals(newKnDnKhsbtCd)) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo10 = new EDataSaEventBO();
//                        resBo10.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
//                        resBo10.setBillId(null);                              // ビルＩＤ(なし)
//                        resBo10.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo10.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo10.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo10.setKeihousbtCd(selOld.getKnDnKhsbtCd());       // 警報種別ＣＤ(削除.監視下限しきい値警報種別)
//                        resBo10.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo10.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MIN);   // 警報識別詳細ＣＤ(2:監視下限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo10, dbo);
//                    }
//
//                    // パターン１１：削除・更新後データ：あり、保全上限しきい値対象フラグ：対象の場合
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更なし
//                    // 保全上限しきい値警報種別ＣＤ：変更あり
//                    if (selOld.getHzUpFlg() == CTaisyoFlgConstants.FLAG_ON
//                            && !oldHzUpKhsbtCd.equals(newHzUpKhsbtCd)) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo11 = new EDataSaEventBO();
//                        resBo11.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
//                        resBo11.setBillId(null);                              // ビルＩＤ(なし)
//                        resBo11.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo11.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo11.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo11.setKeihousbtCd(selOld.getHzUpKhsbtCd());       // 警報種別ＣＤ(削除.保全上限しきい値警報種別)
//                        resBo11.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo11.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MAX);   // 警報識別詳細ＣＤ(3:保全上限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo11, dbo);
//                    }
//
//                    // パターン１２：削除・更新後データ：あり、保全下限しきい値対象フラグ：対象の場合
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更なし
//                    // 保全下限しきい値警報種別ＣＤ：変更あり
//                    if (selOld.getHzDnFlg() == CTaisyoFlgConstants.FLAG_ON
//                            && !oldHzDnKhsbtCd.equals(newHzDnKhsbtCd)) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo12 = new EDataSaEventBO();
//                        resBo12.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
//                        resBo12.setBillId(null);                              // ビルＩＤ(なし)
//                        resBo12.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo12.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo12.setKeihouCd(selOld.getKeisokuCd());            // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo12.setKeihousbtCd(selOld.getHzDnKhsbtCd());       // 警報種別ＣＤ(削除.保全下限しきい値警報種別)
//                        resBo12.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);   // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo12.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MIN);   // 警報識別詳細ＣＤ(4:保全下限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo12, dbo);
//                    }
//
//                    // パターン１３：削除・更新後データ：あり、監視上限しきい値対象フラグ：対象
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更なし
//                    // 監視上限しきい値警報種別ＣＤ：変更なし
//                    // しきい値対応分類ＣＤorしきい値作業警報マスクフラグorしきい値停電マスクフラグ：変更あり
//                    if (selOld.getKnUpFlg() == CTaisyoFlgConstants.FLAG_ON
//                            && oldKnUpKhsbtCd.equals(newKnUpKhsbtCd)
//                            && (!oldKnUpThbriCd.equals(newKnUpThbriCd)
//                                    || !oldKnUpMaskFlg.equals(newKnUpMaskFlg)
//                                    || !oldKnUpTmaskFlg.equals(newKnUpTmaskFlg))) {
//
//                        EDataSaEventBO resBo13 = new EDataSaEventBO();
//
//                        // パラメータを設定します。
//                        resBo13.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);  // データ反映区分ＣＤ(203)
//                        resBo13.setBillId(null);                                        // ビルＩＤ(なし)
//                        resBo13.setXferId(selOld.getXferId());                          // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo13.setSotiId(selOld.getSotiId());                          // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo13.setKeihouCd(selOld.getKeisokuCd());                     // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo13.setKeihousbtCd(selOld.getKnUpKhsbtCd());                // 警報種別ＣＤ(削除.監視上限しきい値警報種別)
//                        resBo13.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo13.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MAX);       // 警報識別詳細ＣＤ(1:監視上限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo13, dbo);
//                    }
//
//                    // パターン１４：削除・更新後データ：あり、監視下限しきい値対象フラグ：対象
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更なし
//                    // 監視下限しきい値警報種別ＣＤ：変更なし
//                    // しきい値対応分類ＣＤorしきい値作業警報マスクフラグorしきい値停電マスクフラグ：変更あり
//                    if (selOld.getKnDnFlg() == CTaisyoFlgConstants.FLAG_ON
//                            && oldKnDnKhsbtCd.equals(newKnDnKhsbtCd)
//                            && (!oldKnDnThbriCd.equals(newKnDnThbriCd)
//                                    || !oldKnDnMaskFlg.equals(newKnDnMaskFlg)
//                                    || !oldKnDnTmaskFlg.equals(newKnDnTmaskFlg))) {
//
//                        EDataSaEventBO resBo14 = new EDataSaEventBO();
//
//                        // パラメータを設定します。
//                        resBo14.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);  // データ反映区分ＣＤ(203)
//                        resBo14.setBillId(null);                                        // ビルＩＤ(なし)
//                        resBo14.setXferId(selOld.getXferId());                          // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo14.setSotiId(selOld.getSotiId());                          // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo14.setKeihouCd(selOld.getKeisokuCd());                     // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo14.setKeihousbtCd(selOld.getKnDnKhsbtCd());                // 警報種別ＣＤ(削除.監視下限しきい値警報種別)
//                        resBo14.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo14.setKeihoSistCd(KeihoSistCdConstants.MONITOR_MIN);       // 警報識別詳細ＣＤ(2:監視下限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo14, dbo);
//                    }
//
//                    // パターン１５：削除・更新後データ：あり、保全上限しきい値対象フラグ：対象の場合
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更なし
//                    // 保全上限しきい値警報種別ＣＤ：変更なし
//                    // しきい値対応分類ＣＤorしきい値作業警報マスクフラグorしきい値停電マスクフラグ：変更あり
//                    if (selOld.getHzUpFlg() == CTaisyoFlgConstants.FLAG_ON
//                            && oldHzUpKhsbtCd.equals(newHzUpKhsbtCd)
//                            && (!oldHzUpThbriCd.equals(newHzUpThbriCd)
//                                    || !oldHzUpMaskFlg.equals(newHzUpMaskFlg)
//                                    || !oldHzUpTmaskFlg.equals(newHzUpTmaskFlg))) {
//
//                        EDataSaEventBO resBo15 = new EDataSaEventBO();
//
//                        // パラメータを設定します。
//                        resBo15.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);  // データ反映区分ＣＤ(203)
//                        resBo15.setBillId(null);                                        // ビルＩＤ(なし)
//                        resBo15.setXferId(selOld.getXferId());                          // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo15.setSotiId(selOld.getSotiId());                          // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo15.setKeihouCd(selOld.getKeisokuCd());                     // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo15.setKeihousbtCd(selOld.getHzUpKhsbtCd());                // 警報種別ＣＤ(削除.保全上限しきい値警報種別)
//                        resBo15.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo15.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MAX);   // 警報識別詳細ＣＤ(3:保全上限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo15, dbo);
//                    }
//
//                    // パターン１６：削除・更新後データ：あり、保全下限しきい値対象フラグ：対象の場合
//                    // 情報転送装置ＩＤor監視装置ＩＤor計測端子番号or計測内容ＣＤ：変更なし
//                    // 保全下限しきい値警報種別ＣＤ：変更なし
//                    // しきい値対応分類ＣＤorしきい値作業警報マスクフラグorしきい値停電マスクフラグ：変更あり
//                    if (selOld.getHzDnFlg() == CTaisyoFlgConstants.FLAG_ON
//                            && oldHzDnKhsbtCd.equals(newHzDnKhsbtCd)
//                            && (!oldHzDnThbriCd.equals(newHzDnThbriCd)
//                                    || !oldHzDnMaskFlg.equals(newHzDnMaskFlg)
//                                    || !oldHzDnTmaskFlg.equals(newHzDnTmaskFlg))) {
//
//                        EDataSaEventBO resBo16 = new EDataSaEventBO();
//
//                        // パラメータを設定します。
//                        resBo16.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);  // データ反映区分ＣＤ(203)
//                        resBo16.setBillId(null);                                        // ビルＩＤ(なし)
//                        resBo16.setXferId(selOld.getXferId());                          // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo16.setSotiId(selOld.getSotiId());                          // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo16.setKeihouCd(selOld.getKeisokuCd());                     // 警報内容ＣＤ(削除.計測内容ＣＤ)
//                        resBo16.setKeihousbtCd(selOld.getHzDnKhsbtCd());                // 警報種別ＣＤ(削除.保全下限しきい値警報種別)
//                        resBo16.setKeihoSibtCd(KeihoSibtCdConstants.MEAS_THRESHOLD);    // 警報識別ＣＤ(2:計測しきい値警報)
//                        resBo16.setKeihoSistCd(KeihoSistCdConstants.MAINTENANCE_MIN);   // 警報識別詳細ＣＤ(4:保全下限)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo16, dbo);
//                    }
//                }
            // CWK2-0139 SI4 削除開始
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@計測En削除更新後データ登録 : (" + count + "件)");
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
 * $Log: MonitorDataInsertEvEsKeisokuReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
